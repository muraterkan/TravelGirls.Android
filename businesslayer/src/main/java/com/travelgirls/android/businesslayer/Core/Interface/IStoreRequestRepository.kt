package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.StoreRequestDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IStoreRequestRepository {
    suspend fun GetAccountStoreRequestStatusAsync(memberId: Int): Result<StoreRequestDTO?>
}