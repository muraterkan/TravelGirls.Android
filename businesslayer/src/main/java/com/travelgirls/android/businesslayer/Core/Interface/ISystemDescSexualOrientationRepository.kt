package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescSexualOrientationDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescSexualOrientationRepository {

    suspend fun GetSexualOrientationsAsync(languageId: Int, count: Int): Result<List<SystemDescSexualOrientationDTO>>
}
