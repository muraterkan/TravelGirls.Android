package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescRelationshipTypeDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescRelationshipTypeRepository {

    suspend fun GetRelationshipTypesAsync(languageId: Int, count: Int): Result<List<SystemDescRelationshipTypeDTO>>
}
