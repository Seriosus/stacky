package com.lyra.stacky.stateManagement

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

/**
 * GlobalStore — DataStore Preferences con:
 * - add / get / flow tipados (primitivos + @Serializable via JSON)
 * - onChange + stopOnChange* (cancelables)
 * - non-blocking API (suspend); getNow() opcional (snapshot)
 * - @PublishedApi internal para inline reified sin romper visibilidad
 */
object GlobalStore {

    // ===== DataStore base =====
    private val Context.ds by preferencesDataStore(name = "global_store")
    private lateinit var appContext: Context

    // Scope global opcional para observers “de app”
    private lateinit var appScope: CoroutineScope

    // Exponer DataStore a funciones inline públicas
    @PublishedApi
    internal val dataStore: DataStore<Preferences>
        get() = appContext.ds

    // JSON accesible desde inline
    @PublishedApi
    internal val json: Json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
        isLenient = true
        prettyPrint = false
    }

    fun init(context: Context, scope: CoroutineScope? = null) {
        appContext = context.applicationContext
        appScope = scope ?: CoroutineScope(SupervisorJob() + Dispatchers.IO)
    }

    // ================== WRITE (non-blocking) ==================
    suspend fun add(key: IntKey, value: Int) =
        dataStore.edit { it[intPreferencesKey(key.name)] = value }

    suspend fun add(key: LongKey, value: Long) =
        dataStore.edit { it[longPreferencesKey(key.name)] = value }

    suspend fun add(key: BoolKey, value: Boolean) =
        dataStore.edit { it[booleanPreferencesKey(key.name)] = value }

    suspend fun add(key: FloatKey, value: Float) =
        dataStore.edit { it[floatPreferencesKey(key.name)] = value }

    suspend fun add(key: DoubleKey, value: Double) =
        dataStore.edit { it[doublePreferencesKey(key.name)] = value }

    suspend fun add(key: StringKey, value: String) =
        dataStore.edit { it[stringPreferencesKey(key.name)] = value }

    suspend fun add(key: StringSetKey, value: Set<String>) =
        dataStore.edit { it[stringSetPreferencesKey(key.name)] = value }

    // Inline + reified para dataclasses @Serializable
    suspend inline fun <reified T : Any> add(key: JsonKey<T>, value: T) =
        dataStore.edit { it[stringPreferencesKey(key.name)] = json.encodeToString(value) }

    // ================== READ (non-blocking snapshot) ==================
    suspend fun get(key: IntKey): Int? =
        dataStore.data.firstOrNull()?.get(intPreferencesKey(key.name))

    suspend fun get(key: LongKey): Long? =
        dataStore.data.firstOrNull()?.get(longPreferencesKey(key.name))

    suspend fun get(key: BoolKey): Boolean? =
        dataStore.data.firstOrNull()?.get(booleanPreferencesKey(key.name))

    suspend fun get(key: FloatKey): Float? =
        dataStore.data.firstOrNull()?.get(floatPreferencesKey(key.name))

    suspend fun get(key: DoubleKey): Double? =
        dataStore.data.firstOrNull()?.get(doublePreferencesKey(key.name))

    suspend fun get(key: StringKey): String? =
        dataStore.data.firstOrNull()?.get(stringPreferencesKey(key.name))

    suspend fun get(key: StringSetKey): Set<String>? =
        dataStore.data.firstOrNull()?.get(stringSetPreferencesKey(key.name))

    suspend inline fun <reified T : Any> get(key: JsonKey<T>): T? =
        dataStore.data.firstOrNull()
            ?.get(stringPreferencesKey(key.name))
            ?.let { runCatching { json.decodeFromString<T>(it) }.getOrNull() }

    // (Opcional) snapshot sin coroutines en tu lado — bloquea brevemente
    fun getBlocking(key: IntKey): Int? = runBlocking { get(key) }
    fun getBlocking(key: LongKey): Long? = runBlocking { get(key) }
    fun getBlocking(key: BoolKey): Boolean? = runBlocking { get(key) }
    fun getBlocking(key: FloatKey): Float? = runBlocking { get(key) }
    fun getBlocking(key: DoubleKey): Double? = runBlocking { get(key) }
    fun getBlocking(key: StringKey): String? = runBlocking { get(key) }
    fun getBlocking(key: StringSetKey): Set<String>? = runBlocking { get(key) }
    inline fun <reified T : Any> getBlocking(key: JsonKey<T>): T? = runBlocking { get(key) }

    // ================== READ (flows) ==================
    fun flow(key: IntKey): Flow<Int?> =
        dataStore.data.map { it[intPreferencesKey(key.name)] }

    fun flow(key: LongKey): Flow<Long?> =
        dataStore.data.map { it[longPreferencesKey(key.name)] }

    fun flow(key: BoolKey): Flow<Boolean?> =
        dataStore.data.map { it[booleanPreferencesKey(key.name)] }

    fun flow(key: FloatKey): Flow<Float?> =
        dataStore.data.map { it[floatPreferencesKey(key.name)] }

    fun flow(key: DoubleKey): Flow<Double?> =
        dataStore.data.map { it[doublePreferencesKey(key.name)] }

    fun flow(key: StringKey): Flow<String?> =
        dataStore.data.map { it[stringPreferencesKey(key.name)] }

    fun flow(key: StringSetKey): Flow<Set<String>?> =
        dataStore.data.map { it[stringSetPreferencesKey(key.name)] }

    inline fun <reified T : Any> flow(key: JsonKey<T>): Flow<T?> =
        dataStore.data.map { prefs ->
            prefs[stringPreferencesKey(key.name)]?.let {
                runCatching { json.decodeFromString<T>(it) }.getOrNull()
            }
        }

    // ================== onChange (cancelable) ==================
    private data class Listener(
        val id: UUID,
        val keyName: String,
        val tag: String?,
        val job: Job
    )
    private val listeners = ConcurrentHashMap<UUID, Listener>()

    /**
     * Observa cambios de una key.
     * @return UUID para cancelar con stopOnChange(id)
     * @param scope si es null, usa scope global de la app
     * @param tag etiqueta opcional para cancelar en lote
     */
    fun <T> onChange(
        key: TypeKey<T>,
        scope: CoroutineScope? = null,
        tag: String? = null,
        action: (T?) -> Unit
    ): UUID {
        @Suppress("UNCHECKED_CAST")
        val f: Flow<T?> = when (key) {
            is IntKey -> flow(key) as Flow<T?>
            is LongKey -> flow(key) as Flow<T?>
            is BoolKey -> flow(key) as Flow<T?>
            is FloatKey -> flow(key) as Flow<T?>
            is DoubleKey -> flow(key) as Flow<T?>
            is StringKey -> flow(key) as Flow<T?>
            is StringSetKey -> flow(key) as Flow<T?>
            is JsonKey<*> -> (flow(key as JsonKey<Any>) as Flow<T?>)
            else -> error("Tipo no soportado: $key")
        }
        val job = f.onEach(action).launchIn(scope ?: appScope)
        val id = UUID.randomUUID()
        listeners[id] = Listener(id, key.name, tag, job)
        return id
    }

    fun stopOnChange(id: UUID) {
        listeners.remove(id)?.job?.cancel()
    }

    fun stopOnChangeByKey(key: TypeKey<*>) {
        val toCancel = listeners.filterValues { it.keyName == key.name }.keys
        toCancel.forEach { stopOnChange(it) }
    }

    fun stopOnChangeByTag(tag: String) {
        val toCancel = listeners.filterValues { it.tag == tag }.keys
        toCancel.forEach { stopOnChange(it) }
    }

    fun stopAllOnChange() {
        listeners.keys.toList().forEach { stopOnChange(it) }
    }

    // ================== Remove / Clear ==================
    suspend fun remove(key: TypeKey<*>) =
        dataStore.edit { it.remove(prefKeyFor(key)) }

    suspend fun clearAll() = dataStore.edit { it.clear() }

    // ================== Utils ==================
    @Suppress("UNCHECKED_CAST")
    private fun prefKeyFor(key: TypeKey<*>): Preferences.Key<Any> = when (key) {
        is IntKey -> intPreferencesKey(key.name) as Preferences.Key<Any>
        is LongKey -> longPreferencesKey(key.name) as Preferences.Key<Any>
        is BoolKey -> booleanPreferencesKey(key.name) as Preferences.Key<Any>
        is FloatKey -> floatPreferencesKey(key.name) as Preferences.Key<Any>
        is DoubleKey -> doublePreferencesKey(key.name) as Preferences.Key<Any>
        is StringKey -> stringPreferencesKey(key.name) as Preferences.Key<Any>
        is StringSetKey -> stringSetPreferencesKey(key.name) as Preferences.Key<Any>
        is JsonKey<*> -> stringPreferencesKey(key.name) as Preferences.Key<Any>
        else -> stringPreferencesKey(key.name) as Preferences.Key<Any>
    }
}
