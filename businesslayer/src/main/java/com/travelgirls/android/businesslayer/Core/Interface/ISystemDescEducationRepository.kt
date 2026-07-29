package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescEducationDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescEducationRepository {

    suspend fun GetEducationsAsync(languageId: Int, count: Int): Result<List<SystemDescEducationDTO>>
}
