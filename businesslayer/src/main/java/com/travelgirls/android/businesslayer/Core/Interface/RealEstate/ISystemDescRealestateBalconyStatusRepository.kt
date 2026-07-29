package com.travelgirls.android.businesslayer.Core.Interface.RealEstate

import com.travelgirls.android.businesslayer.Core.DTO.RealEstate.SystemDescRealestateBalconyStatusDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.RealEstate.SystemDescRealestateBalconyStatusInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.RealEstate.SystemDescRealestateBalconyStatusUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescRealestateBalconyStatusRepository {
    suspend fun GetSystemDescRealestateBalconyStatussAsync(): Result<List<SystemDescRealestateBalconyStatusDTO>>
    suspend fun GetSystemDescRealestateBalconyStatusByIdAsync(systemDescRealestateBalconyStatusId: Int): Result<SystemDescRealestateBalconyStatusUpdateModel>
    suspend fun InsertAsync(model: SystemDescRealestateBalconyStatusInsertModel): Result<SystemDescRealestateBalconyStatusInsertModel>
    suspend fun UpdateAsync(model: SystemDescRealestateBalconyStatusUpdateModel): Result<SystemDescRealestateBalconyStatusUpdateModel>
    suspend fun DeleteAsync(systemDescRealestateBalconyStatusId: Int): Result<Unit>
}