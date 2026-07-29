package com.travelgirls.android.businesslayer.Core.Interface.RealEstate

import com.travelgirls.android.businesslayer.Core.DTO.RealEstate.SystemDescRealestateParkingTypeDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.RealEstate.SystemDescRealestateParkingTypeInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.RealEstate.SystemDescRealestateParkingTypeUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescRealestateParkingTypeRepository {
    suspend fun GetSystemDescRealestateParkingTypesAsync(): Result<List<SystemDescRealestateParkingTypeDTO>>
    suspend fun GetSystemDescRealestateParkingTypeByIdAsync(systemDescRealestateParkingTypeId: Int): Result<SystemDescRealestateParkingTypeUpdateModel>
    suspend fun InsertAsync(model: SystemDescRealestateParkingTypeInsertModel): Result<SystemDescRealestateParkingTypeInsertModel>
    suspend fun UpdateAsync(model: SystemDescRealestateParkingTypeUpdateModel): Result<SystemDescRealestateParkingTypeUpdateModel>
    suspend fun DeleteAsync(systemDescRealestateParkingTypeId: Int): Result<Unit>
}