package dev.nonlog.colorosnative.xposed

import android.content.Context
import android.content.SharedPreferences
import android.os.Handler
import android.os.Looper
import io.github.libxposed.service.XposedService
import io.github.libxposed.service.XposedServiceHelper
import java.util.concurrent.CopyOnWriteArrayList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object AppPrefStore {
    enum class ServiceState {
        CHECKING,
        ACTIVE,
        INACTIVE,
    }

    private const val BIND_GRACE_MS = 850L
    private val services = CopyOnWriteArrayList<XposedService>()
    private val _connected = MutableStateFlow(false)
    val connected: StateFlow<Boolean> = _connected
    private val _serviceState = MutableStateFlow(ServiceState.CHECKING)
    val serviceState: StateFlow<ServiceState> = _serviceState

    private var registered = false

    fun register(context: Context, onConnected: (XposedService) -> Unit = {}) {
        if (registered) {
            if (services.isNotEmpty()) {
                _connected.value = true
                _serviceState.value = ServiceState.ACTIVE
            }
            return
        }
        registered = true
        val app = context.applicationContext
        Handler(Looper.getMainLooper()).postDelayed({
            if (services.isEmpty() && _serviceState.value == ServiceState.CHECKING) {
                _serviceState.value = ServiceState.INACTIVE
            }
        }, BIND_GRACE_MS)
        XposedServiceHelper.registerListener(object : XposedServiceHelper.OnServiceListener {
            override fun onServiceBind(service: XposedService) {
                if (!services.contains(service)) services.add(service)
                _connected.value = true
                _serviceState.value = ServiceState.ACTIVE
                syncNativePrefs(app, service)
                onConnected(service)
            }

            override fun onServiceDied(service: XposedService) {
                services.remove(service)
                val active = services.isNotEmpty()
                _connected.value = active
                _serviceState.value = if (active) ServiceState.ACTIVE else ServiceState.INACTIVE
            }
        })
    }

    fun firstService(): XposedService? = services.firstOrNull()

    fun allServices(): List<XposedService> = services.toList()

    fun localPrefs(context: Context): SharedPreferences =
        context.createDeviceProtectedStorageContext()
            .getSharedPreferences(PrefKeys.GROUP_NATIVE, Context.MODE_PRIVATE)

    fun getBool(context: Context, key: String, default: Boolean = false): Boolean =
        localPrefs(context).getBoolean(key, default)

    fun setBool(context: Context, key: String, value: Boolean) {
        localPrefs(context).edit().putBoolean(key, value).apply()
        services.forEach { svc ->
            runCatching {
                svc.getRemotePreferences(PrefKeys.GROUP_NATIVE).edit().putBoolean(key, value).apply()
            }
        }
    }

    fun getInt(context: Context, key: String, default: Int = 0): Int =
        localPrefs(context).getInt(key, default)

    fun setInt(context: Context, key: String, value: Int) {
        localPrefs(context).edit().putInt(key, value).apply()
        services.forEach { svc ->
            runCatching {
                svc.getRemotePreferences(PrefKeys.GROUP_NATIVE).edit().putInt(key, value).apply()
            }
        }
    }

    fun getString(context: Context, key: String, default: String? = null): String? =
        localPrefs(context).getString(key, default)

    fun setString(context: Context, key: String, value: String?) {
        localPrefs(context).edit().apply {
            if (value == null) remove(key) else putString(key, value)
        }.apply()
        services.forEach { svc ->
            runCatching {
                svc.getRemotePreferences(PrefKeys.GROUP_NATIVE).edit().apply {
                    if (value == null) remove(key) else putString(key, value)
                }.apply()
            }
        }
    }

    fun syncNativePrefs(context: Context, service: XposedService) {
        val local = localPrefs(context).all
        if (local.isEmpty()) return
        runCatching {
            val editor = service.getRemotePreferences(PrefKeys.GROUP_NATIVE).edit()
            local.forEach { (k, v) ->
                when (v) {
                    is Boolean -> editor.putBoolean(k, v)
                    is Int -> editor.putInt(k, v)
                    is String -> editor.putString(k, v)
                }
            }
            editor.apply()
        }
    }
}
