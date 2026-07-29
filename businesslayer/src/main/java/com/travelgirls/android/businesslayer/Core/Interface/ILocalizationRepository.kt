package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.ResourceDTO
import com.travelgirls.android.businesslayer.Core.Enums.EApplicationLanguage
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ILocalizationRepository {

    suspend fun GetResourcesAsync(
        language: EApplicationLanguage,
        count: Int = 10000
    ): Result<List<ResourceDTO>>
}