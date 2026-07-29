package com.travelgirls.android.businesslayer.Core.Interface.RealEstate

import com.travelgirls.android.businesslayer.Core.DTO.RealEstate.SystemDescRealestateTotalFloorsDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.RealEstate.SystemDescRealestateTotalFloorsInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.RealEstate.SystemDescRealestateTotalFloorsUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescRealestateTotalFloorsRepository {
    suspend fun GetSystemDescRealestateTotalFloorssAsync(): Result<List<SystemDescRealestateTotalFloorsDTO>>
    suspend fun GetSystemDescRealestateTotalFloorsByIdAsync(systemDescRealestateTotalFloorsId: Int): Result<SystemDescRealestateTotalFloorsUpdateModel>
    suspend fun InsertAsync(model: SystemDescRealestateTotalFloorsInsertModel): Result<SystemDescRealestateTotalFloorsInsertModel>
    suspend fun UpdateAsync(model: SystemDescRealestateTotalFloorsUpdateModel): Result<SystemDescRealestateTotalFloorsUpdateModel>
    suspend fun DeleteAsync(systemDescRealestateTotalFloorsId: Int): Result<Unit>
}