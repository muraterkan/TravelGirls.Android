package com.travelgirls.android.businesslayer.Core.Interface.RealEstate

import com.travelgirls.android.businesslayer.Core.DTO.RealEstate.SystemDescRealestateFloorLocationDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.RealEstate.SystemDescRealestateFloorLocationInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.RealEstate.SystemDescRealestateFloorLocationUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescRealestateFloorLocationRepository {
    suspend fun GetSystemDescRealestateFloorLocationsAsync(): Result<List<SystemDescRealestateFloorLocationDTO>>
    suspend fun GetSystemDescRealestateFloorLocationByIdAsync(systemDescRealestateFloorLocationId: Int): Result<SystemDescRealestateFloorLocationUpdateModel>
    suspend fun InsertAsync(model: SystemDescRealestateFloorLocationInsertModel): Result<SystemDescRealestateFloorLocationInsertModel>
    suspend fun UpdateAsync(model: SystemDescRealestateFloorLocationUpdateModel): Result<SystemDescRealestateFloorLocationUpdateModel>
    suspend fun DeleteAsync(systemDescRealestateFloorLocationId: Int): Result<Unit>
}