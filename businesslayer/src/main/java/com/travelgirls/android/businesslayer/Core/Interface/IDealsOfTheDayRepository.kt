package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.DealsOfTheDayDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IDealsOfTheDayRepository {
    suspend fun GetDealsOfTheDaysAsync(languageId: Int, count: Int = 8): Result<List<DealsOfTheDayDTO>>
}
