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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FontDownload
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.rounded.FontDownload
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.nonlog.colorosnative.font.SystemFontStore
import dev.nonlog.colorosnative.ui.ColorOSNativeTheme
import dev.nonlog.colorosnative.ui.NativeUiScreen
import dev.nonlog.colorosnative.ui.SystemFontsScreen
import dev.nonlog.colorosnative.ui.VersionPill
import dev.nonlog.colorosnative.ui.navBarSurfaceColor
import dev.nonlog.colorosnative.ui.pageBackgroundColor
import dev.nonlog.colorosnative.xposed.AppPrefStore
import kotlinx.coroutines.launch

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

    /**
     * Requests the highest refresh-rate display mode (120Hz on OnePlus 12) matching current
     * physical resolution so ColorOS Auto Refresh Rate does not cap the module UI at 60Hz.
     */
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ColorOSNativeApp() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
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
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(
                message = message,
                duration = SnackbarDuration.Short,
            )
        }
    }

    fun showRebootHint(message: String, restartZygote: Boolean) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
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

    val bgColor = pageBackgroundColor()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = bgColor,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                scrollBehavior = scrollBehavior,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = bgColor,
                    scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                ),
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = stringResource(if (tab == 0) R.string.app_name else R.string.nav_system_fonts),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false),
                        )
                        VersionPill(versionName = BuildConfig.VERSION_NAME)
                    }
                },
                actions = {
                    IconButton(onClick = { menuExpanded = true }) {
                        Icon(
                            imageVector = Icons.Outlined.RestartAlt,
                            contentDescription = stringResource(R.string.action_restart_menu),
                        )
                    }
                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false },
                    ) {
                        DropdownMenuItem(
                            leadingIcon = { Icon(Icons.Outlined.Refresh, contentDescription = null) },
                            text = {
                                Column {
                                    Text(
                                        text = stringResource(R.string.action_restart_systemui),
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold,
                                    )
                                    Text(
                                        text = stringResource(R.string.action_restart_systemui_desc),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            },
                            onClick = {
                                menuExpanded = false
                                triggerRestartSystemUi()
                            },
                        )
                        DropdownMenuItem(
                            leadingIcon = { Icon(Icons.Outlined.RestartAlt, contentDescription = null) },
                            text = {
                                Column {
                                    Text(
                                        text = stringResource(R.string.action_soft_reboot),
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold,
                                    )
                                    Text(
                                        text = stringResource(R.string.action_soft_reboot_desc),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            },
                            onClick = {
                                menuExpanded = false
                                triggerSoftReboot()
                            },
                        )
                    }
                },
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = navBarSurfaceColor(),
                tonalElevation = 0.dp,
            ) {
                NavigationBarItem(
                    selected = tab == 0,
                    onClick = { tab = 0 },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                    ),
                    icon = {
                        Icon(
                            imageVector = if (tab == 0) Icons.Rounded.Tune else Icons.Outlined.Tune,
                            contentDescription = null,
                        )
                    },
                    label = {
                        Text(
                            text = stringResource(R.string.nav_native_ui),
                            fontWeight = if (tab == 0) FontWeight.SemiBold else FontWeight.Normal,
                        )
                    },
                )
                NavigationBarItem(
                    selected = tab == 1,
                    onClick = { tab = 1 },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                    ),
                    icon = {
                        Icon(
                            imageVector = if (tab == 1) Icons.Rounded.FontDownload else Icons.Outlined.FontDownload,
                            contentDescription = null,
                        )
                    },
                    label = {
                        Text(
                            text = stringResource(R.string.nav_system_fonts),
                            fontWeight = if (tab == 1) FontWeight.SemiBold else FontWeight.Normal,
                        )
                    },
                )
            }
        },
    ) { padding ->
        if (tab == 0) {
            NativeUiScreen(
                padding = padding,
                serviceState = serviceState,
                onRestartSystemUi = ::triggerRestartSystemUi,
                onSoftReboot = ::triggerSoftReboot,
                onNotify = ::showInfoSnackbar,
            )
        } else {
            SystemFontsScreen(
                padding = padding,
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
