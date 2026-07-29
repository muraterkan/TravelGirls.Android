package com.travelgirls.android.businesslayer.Core.Repository

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescSmokingHabitDTO
import com.travelgirls.android.businesslayer.Core.Interface.ISystemDescSmokingHabitRepository
import com.travelgirls.android.businesslayer.Core.Network.ApiClient
import com.travelgirls.android.businesslayer.Core.Network.ApiRoutes
import com.travelgirls.android.businesslayer.Core.Util.Result

class SystemDescSmokingHabitRepository(
    private val apiClient: ApiClient = ApiClient
) : ISystemDescSmokingHabitRepository {

    override suspend fun GetSmokingHabitsAsync(
        languageId: Int,
        count: Int
    ): Result<List<SystemDescSmokingHabitDTO>> {
        return apiClient.GetAsync(
            baseUrl = ApiRoutes.GLOBALIZATION_MASTER_DATA_BASE_URL,
            method = "GetSystemDescSmokingHabitsAsync",
            query = "languageId=$languageId&count=$count"
        )
    }
}
