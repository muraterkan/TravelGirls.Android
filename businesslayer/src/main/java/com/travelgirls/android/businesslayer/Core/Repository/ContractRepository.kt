package com.travelgirls.android.businesslayer.Core.Repository

import com.travelgirls.android.businesslayer.Core.DTO.ContractDTO
import com.travelgirls.android.businesslayer.Core.Interface.IContractRepository
import com.travelgirls.android.businesslayer.Core.Network.ApiClient
import com.travelgirls.android.businesslayer.Core.Network.ApiRoutes
import com.travelgirls.android.businesslayer.Core.Util.Result

class ContractRepository(
    private val apiClient: ApiClient = ApiClient
) : IContractRepository {

    override suspend fun GetOrderStoreContractAsync(orderKey: String, storeKey: String): Result<ContractDTO?> {
        return apiClient.GetAsync(
            baseUrl = ApiRoutes.COMMERCE_SUPPORT_ORDER_BASE_URL,
            method = "GetOrderStoreContractAsync",
            query = "orderKey=$orderKey&storeKey=$storeKey"
        )
    }
}