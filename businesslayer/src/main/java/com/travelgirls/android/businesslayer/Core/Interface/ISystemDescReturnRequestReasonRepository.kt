package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescReturnRequestReasonDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.SystemDescReturnRequestReasonInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.SystemDescReturnRequestReasonUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescReturnRequestReasonRepository {

    suspend fun GetSystemDescReturnRequestReasonsAsync(
        count: Int
    ): Result<List<SystemDescReturnRequestReasonDTO>>

    suspend fun GetSystemDescReturnRequestReasonByIdAsync(
        systemDescReturnRequestReasonId: Int
    ): Result<SystemDescReturnRequestReasonUpdateModel?>

    suspend fun GetSystemDescReturnRequestReasonByIdExtendedAsync(
        systemDescReturnRequestReasonId: Int
    ): Result<SystemDescReturnRequestReasonDTO?>

    suspend fun InsertAsync(
        model: SystemDescReturnRequestReasonInsertModel
    ): Result<Unit>

    suspend fun UpdateAsync(
        model: SystemDescReturnRequestReasonUpdateModel
    ): Result<Unit>

    suspend fun DeleteAsync(
        systemDescReturnRequestReasonId: Int
    ): Result<Unit>
}