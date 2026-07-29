package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescMatchConstraintTypeDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.SystemDescMatchConstraintTypeInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.SystemDescMatchConstraintTypeUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescMatchConstraintTypeRepository {

    suspend fun GetSystemDescMatchConstraintTypesAsync(
        languageId: Int,
        count: Int
    ): Result<List<SystemDescMatchConstraintTypeDTO>>

    suspend fun GetSystemDescMatchConstraintTypeByIdAsync(
        systemDescMatchConstraintTypeId: Int
    ): Result<SystemDescMatchConstraintTypeUpdateModel?>

    suspend fun GetSystemDescMatchConstraintTypeByIdExtendedAsync(
        languageId: Int,
        systemDescMatchConstraintTypeId: Int
    ): Result<SystemDescMatchConstraintTypeDTO?>

    suspend fun InsertAsync(
        model: SystemDescMatchConstraintTypeInsertModel
    ): Result<Unit>

    suspend fun UpdateAsync(
        model: SystemDescMatchConstraintTypeUpdateModel
    ): Result<Unit>

    suspend fun DeleteAsync(
        systemDescMatchConstraintTypeId: Int
    ): Result<Unit>
}