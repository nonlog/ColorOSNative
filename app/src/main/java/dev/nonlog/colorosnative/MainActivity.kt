package dev.nonlog.colorosnative

import android.content.Context
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.View
import android.view.ViewTreeObserver
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FontDownload
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.rounded.FontDownload
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import dev.nonlog.colorosnative.font.SystemFontStore
import dev.nonlog.colorosnative.ui.ColorOSNativeTheme
import dev.nonlog.colorosnative.ui.NativeUiScreen
import dev.nonlog.colorosnative.ui.SystemFontsScreen
import dev.nonlog.colorosnative.ui.navBarSurfaceColor
import dev.nonlog.colorosnative.ui.pageBackgroundColor
import dev.nonlog.colorosnative.xposed.AppPrefStore
import kotlinx.coroutines.launch
import top.yukonga.miuix.kmp.basic.DropdownImpl
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.IconButton
import top.yukonga.miuix.kmp.basic.ListPopupColumn
import top.yukonga.miuix.kmp.basic.MiuixScrollBehavior
import top.yukonga.miuix.kmp.basic.NavigationBar
import top.yukonga.miuix.kmp.basic.NavigationBarItem
import top.yukonga.miuix.kmp.basic.PopupPositionProvider
import top.yukonga.miuix.kmp.basic.Scaffold
import top.yukonga.miuix.kmp.basic.SnackbarDuration
import top.yukonga.miuix.kmp.basic.SnackbarHost
import top.yukonga.miuix.kmp.basic.SnackbarHostState
import top.yukonga.miuix.kmp.basic.SnackbarResult
import top.yukonga.miuix.kmp.basic.TopAppBar
import top.yukonga.miuix.kmp.overlay.OverlayListPopup
import top.yukonga.miuix.kmp.theme.MiuixTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val launchUptime = SystemClock.uptimeMillis()
        super.onCreate(savedInstanceState)
        AppPrefStore.register(this) { service ->
            SystemFontStore.enqueueSync { SystemFontStore.sync(applicationContext, service) }
        }
        val content: View = findViewById(android.R.id.content)
        content.viewTreeObserver.addOnPreDrawListener(object : ViewTreeObserver.OnPreDrawListener {
            override fun onPreDraw(): Boolean {
                val hold = AppPrefStore.serviceState.value == AppPrefStore.ServiceState.CHECKING &&
                    (SystemClock.uptimeMillis() - launchUptime) < 180L
                return if (hold) {
                    false
                } else {
                    content.viewTreeObserver.removeOnPreDrawListener(this)
                    true
                }
            }
        })
        enableEdgeToEdge()
        requestHighRefreshRate()
        setContent {
            ColorOSNativeTheme {
                ColorOSNativeApp()
            }
        }
    }

    private fun requestHighRefreshRate() {
        runCatching {
            val disp = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) display else {
                @Suppress("DEPRECATION")
                windowManager.defaultDisplay
            } ?: return
            val active = disp.mode
            val best = disp.supportedModes
                .filter { it.physicalWidth == active.physicalWidth && it.physicalHeight == active.physicalHeight }
                .maxByOrNull { it.refreshRate }
            val lp = window.attributes
            if (best != null && best.modeId != active.modeId) {
                lp.preferredDisplayModeId = best.modeId
            }
            lp.preferredRefreshRate = best?.refreshRate ?: 120f
            window.attributes = lp
        }
    }
}

@Composable
private fun ColorOSNativeApp() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val scrollBehavior = MiuixScrollBehavior()
    val serviceState by AppPrefStore.serviceState.collectAsState()
    var tab by remember { mutableIntStateOf(0) }
    var menuExpanded by remember { mutableStateOf(false) }

    fun triggerRestartSystemUi() {
        runRootCommand(
            context = context,
            cmd = "killall com.android.systemui",
            okMsg = context.getString(R.string.toast_systemui_restarted),
        )
    }

    fun triggerSoftReboot() {
        SystemFontStore.whenReady(
            context,
            action = {
                runRootCommand(
                    context = context,
                    cmd = "setprop ctl.restart zygote",
                    okMsg = context.getString(R.string.toast_soft_rebooting),
                )
            },
            onFailure = { err ->
                Handler(Looper.getMainLooper()).post {
                    Toast.makeText(
                        context,
                        context.getString(R.string.toast_font_prepare_failed, err.message ?: ""),
                        Toast.LENGTH_LONG,
                    ).show()
                }
            },
        )
    }

    fun showInfoSnackbar(message: String) {
        scope.launch {
            snackbarHostState.newestSnackbarData()?.dismiss()
            snackbarHostState.showSnackbar(
                message = message,
                duration = SnackbarDuration.Short,
            )
        }
    }

    fun showRebootHint(message: String, restartZygote: Boolean) {
        scope.launch {
            snackbarHostState.newestSnackbarData()?.dismiss()
            val actionLabel = context.getString(
                if (restartZygote) R.string.snackbar_action_soft_reboot else R.string.snackbar_action_restart_ui
            )
            val res = snackbarHostState.showSnackbar(
                message = message,
                actionLabel = actionLabel,
                duration = SnackbarDuration.Long,
            )
            if (res == SnackbarResult.ActionPerformed) {
                if (restartZygote) triggerSoftReboot() else triggerRestartSystemUi()
            }
        }
    }

    val titleText = stringResource(if (tab == 0) R.string.app_name else R.string.nav_system_fonts)

    Scaffold(
        containerColor = pageBackgroundColor(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = titleText,
                largeTitle = titleText,
                subtitle = "v${BuildConfig.VERSION_NAME}",
                scrollBehavior = scrollBehavior,
                actions = {
                    Box(modifier = Modifier.padding(end = 6.dp)) {
                        IconButton(
                            onClick = { menuExpanded = true },
                            holdDownState = menuExpanded,
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.RestartAlt,
                                contentDescription = stringResource(R.string.action_restart_menu),
                                tint = MiuixTheme.colorScheme.onBackground,
                            )
                        }
                        OverlayListPopup(
                            show = menuExpanded,
                            alignment = PopupPositionProvider.Align.TopEnd,
                            onDismissRequest = { menuExpanded = false },
                        ) {
                            ListPopupColumn {
                                DropdownImpl(
                                    text = stringResource(R.string.action_restart_systemui),
                                    optionSize = 2,
                                    isSelected = false,
                                    index = 0,
                                    onSelectedIndexChange = {
                                        menuExpanded = false
                                        triggerRestartSystemUi()
                                    },
                                )
                                DropdownImpl(
                                    text = stringResource(R.string.action_soft_reboot),
                                    optionSize = 2,
                                    isSelected = false,
                                    index = 1,
                                    onSelectedIndexChange = {
                                        menuExpanded = false
                                        triggerSoftReboot()
                                    },
                                )
                            }
                        }
                    }
                },
            )
        },
        bottomBar = {
            NavigationBar(
                color = navBarSurfaceColor(),
                showDivider = true,
            ) {
                NavigationBarItem(
                    selected = tab == 0,
                    onClick = { tab = 0 },
                    icon = if (tab == 0) Icons.Rounded.Tune else Icons.Outlined.Tune,
                    label = stringResource(R.string.nav_native_ui),
                )
                NavigationBarItem(
                    selected = tab == 1,
                    onClick = { tab = 1 },
                    icon = if (tab == 1) Icons.Rounded.FontDownload else Icons.Outlined.FontDownload,
                    label = stringResource(R.string.nav_system_fonts),
                )
            }
        },
    ) { padding ->
        if (tab == 0) {
            NativeUiScreen(
                padding = padding,
                scrollBehavior = scrollBehavior,
                serviceState = serviceState,
                onRestartSystemUi = ::triggerRestartSystemUi,
                onSoftReboot = ::triggerSoftReboot,
                onNotify = ::showInfoSnackbar,
            )
        } else {
            SystemFontsScreen(
                padding = padding,
                scrollBehavior = scrollBehavior,
                serviceState = serviceState,
                onFontApplied = { msg -> showRebootHint(msg, restartZygote = true) },
            )
        }
    }
}

private fun runRootCommand(context: Context, cmd: String, okMsg: String) {
    Thread {
        val ok = runCatching {
            val p = Runtime.getRuntime().exec(arrayOf("su", "-c", cmd))
            p.waitFor() == 0
        }.getOrDefault(false)
        Handler(Looper.getMainLooper()).post {
            Toast.makeText(
                context,
                if (ok) okMsg else context.getString(R.string.toast_root_failed),
                Toast.LENGTH_SHORT,
            ).show()
        }
    }.start()
}
