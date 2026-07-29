package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescBodyTypeDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescBodyTypeRepository {

    suspend fun GetBodyTypesAsync(languageId: Int, count: Int): Result<List<SystemDescBodyTypeDTO>>
}
