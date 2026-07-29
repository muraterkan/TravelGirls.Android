package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescDatingPurposeDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescDatingPurposeRepository {

    suspend fun GetDatingPurposesAsync(languageId: Int, count: Int): Result<List<SystemDescDatingPurposeDTO>>
}
