package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.ContractDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IContractRepository {

    suspend fun GetOrderStoreContractAsync(orderKey: String, storeKey: String): Result<ContractDTO?>
}