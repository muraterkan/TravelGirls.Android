package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescCargoDesiDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.SystemDescCargoDesiInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.SystemDescCargoDesiUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescCargoDesiRepository {

    suspend fun GetSystemDescCargoDesisAsync(
        count: Int
    ): Result<List<SystemDescCargoDesiDTO>>

    suspend fun GetSystemDescCargoDesiByIdAsync(
        systemDescCargoDesiId: Int
    ): Result<SystemDescCargoDesiUpdateModel?>

    suspend fun GetSystemDescCargoDesiByIdExtendedAsync(
        systemDescCargoDesiId: Int
    ): Result<SystemDescCargoDesiDTO?>

    suspend fun InsertAsync(
        model: SystemDescCargoDesiInsertModel
    ): Result<Unit>

    suspend fun UpdateAsync(
        model: SystemDescCargoDesiUpdateModel
    ): Result<Unit>

    suspend fun DeleteAsync(
        systemDescCargoDesiId: Int
    ): Result<Unit>
}