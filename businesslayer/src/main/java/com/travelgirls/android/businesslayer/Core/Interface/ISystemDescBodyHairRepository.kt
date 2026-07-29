package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescBodyHairDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescBodyHairRepository {

    suspend fun GetBodyHairsAsync(languageId: Int, count: Int): Result<List<SystemDescBodyHairDTO>>
}
