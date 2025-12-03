package com.lyra.stacky.types.actionables

import com.lyra.stacky.components.reactions.domain.ReactionStateCount
import com.lyra.stacky.components.reactions.domain.UserReactionState
import com.lyra.stacky.types.ReactionState

interface ReactionSupport {
    /**
     * Cambia la reacción del usuario de la sesión sobre el FeedItem
     *
     * @param reactionState la reacción a agregar al FeedItem (reemplaza si ya existe)
     */
    suspend fun setReactionState(reactionState: ReactionState): Result<ReactionStateCount>

    /**
     * Listar todos los usuarios organizados por reacción sobre el FeedItem en un `reactionState` específico
     *
     * Ya que esta función retornaría un resultado potencialmente enorme, es necesario el uso de paginación
     *
     * @param offset posición inicial desde donde iniciará la paginación
     * @param limit cantidad de resultados deseada
     */
    suspend fun getUserReactionStates(reactionState: ReactionState, offset: Int = 0, limit: Int = 20): Result<List<UserReactionState>>
}