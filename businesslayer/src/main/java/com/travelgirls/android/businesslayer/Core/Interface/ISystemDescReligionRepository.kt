package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescReligionDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescReligionRepository {

    suspend fun GetReligionsAsync(languageId: Int, count: Int): Result<List<SystemDescReligionDTO>>
}
