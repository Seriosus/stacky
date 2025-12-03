package com.lyra.stacky.types.actionables

import com.lyra.stacky.components.mediaAsset.domain.MediaAsset


interface MediaAssetSupport {
    /**
     * Obtener el recurso completo de multimedia
     */
    suspend fun getMedia(): Result<MediaAsset>
}