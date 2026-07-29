package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.PropertyRoomDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.PropertyRoomInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.PropertyRoomUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IPropertyRoomRepository {

    suspend fun GetPropertyRoomsAsync(
        count: Int
    ): Result<List<PropertyRoomDTO>>

    suspend fun GetPropertyRoomsByPropertyIdAsync(
        propertyId: Int,
        count: Int
    ): Result<List<PropertyRoomDTO>>

    suspend fun GetPropertyRoomByIdAsync(
        propertyRoomId: Int
    ): Result<PropertyRoomUpdateModel?>

    suspend fun GetPropertyRoomByIdExtendedAsync(
        propertyRoomId: Int
    ): Result<PropertyRoomDTO?>

    suspend fun InsertAsync(
        model: PropertyRoomInsertModel
    ): Result<Unit>

    suspend fun UpdateAsync(
        model: PropertyRoomUpdateModel
    ): Result<Unit>

    suspend fun DeleteAsync(
        propertyRoomId: Int
    ): Result<Unit>
}