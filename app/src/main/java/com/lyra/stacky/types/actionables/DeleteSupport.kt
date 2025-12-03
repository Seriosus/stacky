package com.lyra.stacky.types.actionables

import com.lyra.stacky.types.RowItem

interface DeleteSupport<T: RowItem> {
    /**
     * Elimina la entidad basado en ID interno
     */
    suspend fun delete(): Result<T?>
}