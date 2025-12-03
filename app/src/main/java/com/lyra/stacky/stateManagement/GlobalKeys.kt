package com.lyra.stacky.stateManagement

// ===== Keys tipadas (autocomplete) =====
sealed interface TypeKey<T> { val name: String }

class IntKey(override val name: String) : TypeKey<Int>
class LongKey(override val name: String) : TypeKey<Long>
class BoolKey(override val name: String) : TypeKey<Boolean>
class FloatKey(override val name: String) : TypeKey<Float>
class DoubleKey(override val name: String) : TypeKey<Double>
class StringKey(override val name: String) : TypeKey<String>
class StringSetKey(override val name: String) : TypeKey<Set<String>>

/** Para dataclasses serializables via JSON */
class JsonKey<T : Any>(override val name: String) : TypeKey<T>

// ===== Ejemplo de llaves (ajústalas a tu app) =====
object Keys {
    // Primitivos
//    val level = IntKey("level")
//    val loggedIn = BoolKey("loggedIn")
//    val ratio = FloatKey("ratio")
//    val pi = DoubleKey("pi")
//    val userName = StringKey("userName")
//    val tags = StringSetKey("tags")

    val userId = StringKey("userId")

    // Dataclass @Serializable
//    val userData = JsonKey<YourUser>("userData")
}