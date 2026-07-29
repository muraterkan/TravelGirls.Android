package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescComplaintStatusDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.SystemDescComplaintStatusInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.SystemDescComplaintStatusUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescComplaintStatusRepository {

    suspend fun GetSystemDescComplaintStatusesAsync(
        count: Int
    ): Result<List<SystemDescComplaintStatusDTO>>

    suspend fun GetSystemDescComplaintStatusByIdAsync(
        systemDescComplaintStatusId: Int
    ): Result<SystemDescComplaintStatusUpdateModel?>

    suspend fun GetSystemDescComplaintStatusByIdExtendedAsync(
        systemDescComplaintStatusId: Int
    ): Result<SystemDescComplaintStatusDTO?>

    suspend fun InsertAsync(
        model: SystemDescComplaintStatusInsertModel
    ): Result<Unit>

    suspend fun UpdateAsync(
        model: SystemDescComplaintStatusUpdateModel
    ): Result<Unit>

    suspend fun DeleteAsync(
        systemDescComplaintStatusId: Int
    ): Result<Unit>
}