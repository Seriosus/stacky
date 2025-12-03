package com.lyra.stacky.types.actionables

import com.lyra.stacky.components.comment.domain.Comment
import com.lyra.stacky.components.mediaAsset.domain.MediaAsset


interface CommentSupport {
    /**
     * Agregar un comentario
     *
     * @param body contenido de texto
     * @param mediaAssets lista de media
     */
    suspend fun addComment(body: String, mediaAssets: List<MediaAsset>?): Result<Comment>
}