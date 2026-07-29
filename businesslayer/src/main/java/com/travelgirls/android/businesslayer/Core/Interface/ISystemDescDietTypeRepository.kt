package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescDietTypeDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescDietTypeRepository {

    suspend fun GetDietTypesAsync(languageId: Int, count: Int): Result<List<SystemDescDietTypeDTO>>
}
