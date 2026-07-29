package com.travelgirls.android.businesslayer.Core.Repository

import com.travelgirls.android.businesslayer.Core.DTO.StatusOverviewDTO
import com.travelgirls.android.businesslayer.Core.Interface.IStatusRepository
import com.travelgirls.android.businesslayer.Core.Network.ApiClient
import com.travelgirls.android.businesslayer.Core.Network.ApiRoutes
import com.travelgirls.android.businesslayer.Core.Util.Result

class StatusRepository(
    private val apiClient: ApiClient = ApiClient
) : IStatusRepository {

    override suspend fun GetOverviewAsync(): Result<StatusOverviewDTO?> {
        return apiClient.GetAsync(
            baseUrl = ApiRoutes.STATUS_BASE_URL,
            method = "overview"
        )
    }
}