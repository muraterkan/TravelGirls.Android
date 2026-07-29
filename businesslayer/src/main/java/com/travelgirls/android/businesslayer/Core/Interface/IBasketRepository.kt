package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.BasketDTO
import com.travelgirls.android.businesslayer.Core.DTO.BasketInsertResponse
import com.travelgirls.android.businesslayer.Core.DTO.BasketQuantityUpdateResponse
import com.travelgirls.android.businesslayer.Core.DTO.BasketSummaryDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.BasketInsertRequest
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.BasketQuantityUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IBasketRepository {

    suspend fun GetBasketsAsync(
        memberId: Int,
        count: Int
    ): Result<List<BasketDTO>>

    suspend fun GetBasketSummaryAsync(
        memberId: Int
    ): Result<BasketSummaryDTO>

    suspend fun InsertBasketItemAsync(
        memberId: Int,
        request: BasketInsertRequest
    ): Result<BasketInsertResponse>

    suspend fun UpdateBasketQuantityAsync(
        memberId: Int,
        request: BasketQuantityUpdateModel
    ): Result<BasketQuantityUpdateResponse>

    suspend fun DeleteBasketItemAsync(
        memberId: Int,
        basketId: Int
    ): Result<Any?>

    suspend fun MoveBasketToFavoriteAsync(
        basketId: Int
    ): Result<Any?>
}