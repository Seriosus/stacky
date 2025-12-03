package com.lyra.stacky.types.actionables

import com.lyra.stacky.components.mediaAsset.domain.MediaAsset
import com.lyra.stacky.types.RowItem

interface EditSupport<T: RowItem> {
    /**
     * Modificar Post/Comment basado en ID interno
     *
     * @param body contenido de texto
     * @param mediaAssets lista de media asociado al RowItem
     */
    suspend fun edit(body: String?, mediaAssets: List<MediaAsset>?): Result<T?>
}