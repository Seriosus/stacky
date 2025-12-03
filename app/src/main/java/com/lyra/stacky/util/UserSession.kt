package com.lyra.stacky.util

// UserSession.kt
import android.content.Context
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

object UserSession {
    private lateinit var appContext: Context

    // DataStore (preferences)
    private val Context.sessionDataStore by preferencesDataStore(name = "session")
    private val KEY_USER_ID = stringPreferencesKey("user_id")

    // Estado en memoria (reactivo)
    private val _userId = MutableStateFlow<String?>(null)
    val userId: StateFlow<String?> = _userId.asStateFlow()

    fun init(context: Context) {
        appContext = context.applicationContext
        // Carga inicial + escucha cambios persistidos
        appContext.sessionDataStore.data
            .map { it[KEY_USER_ID] }
            .onEach { _userId.value = it }
            .launchIn(CoroutineScope(SupervisorJob() + Dispatchers.Default))
    }

    suspend fun setUserId(id: String?) {
        appContext.sessionDataStore.edit { prefs ->
            if (id == null) prefs.remove(KEY_USER_ID) else prefs[KEY_USER_ID] = id
        }
        // _userId se actualizará por el flow de DataStore; esto es opcional:
        _userId.value = id
    }

    // Útil cuando solo quieres leer una vez (ej: en un repo)
    fun currentUserId(): String? = _userId.value
}
