package com.travelgirls.android.businesslayer.Core.Repository

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescBodyTypeDTO
import com.travelgirls.android.businesslayer.Core.Interface.ISystemDescBodyTypeRepository
import com.travelgirls.android.businesslayer.Core.Network.ApiClient
import com.travelgirls.android.businesslayer.Core.Network.ApiRoutes
import com.travelgirls.android.businesslayer.Core.Util.Result

class SystemDescBodyTypeRepository(
    private val apiClient: ApiClient = ApiClient
) : ISystemDescBodyTypeRepository {

    override suspend fun GetBodyTypesAsync(languageId: Int, count: Int): Result<List<SystemDescBodyTypeDTO>> {
        return apiClient.GetAsync(
            baseUrl = ApiRoutes.GLOBALIZATION_MASTER_DATA_BASE_URL,
            method = "GetSystemDescBodyTypesAsync",
            query = "languageId=$languageId&count=$count"
        )
    }
}
