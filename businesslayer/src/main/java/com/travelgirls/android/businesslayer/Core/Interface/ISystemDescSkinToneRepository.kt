package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescSkinToneDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescSkinToneRepository {

    suspend fun GetSkinTonesAsync(languageId: Int, count: Int): Result<List<SystemDescSkinToneDTO>>
}
