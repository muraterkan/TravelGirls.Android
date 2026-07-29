package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescPubicHairDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescPubicHairRepository {

    suspend fun GetPubicHairsAsync(languageId: Int, count: Int): Result<List<SystemDescPubicHairDTO>>
}
