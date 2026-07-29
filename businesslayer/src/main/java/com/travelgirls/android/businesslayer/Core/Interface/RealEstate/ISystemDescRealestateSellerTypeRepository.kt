package com.travelgirls.android.businesslayer.Core.Interface.RealEstate

import com.travelgirls.android.businesslayer.Core.DTO.RealEstate.SystemDescRealestateSellerTypeDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.RealEstate.SystemDescRealestateSellerTypeInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.RealEstate.SystemDescRealestateSellerTypeUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescRealestateSellerTypeRepository {
    suspend fun GetSystemDescRealestateSellerTypesAsync(): Result<List<SystemDescRealestateSellerTypeDTO>>
    suspend fun GetSystemDescRealestateSellerTypeByIdAsync(systemDescRealestateSellerTypeId: Int): Result<SystemDescRealestateSellerTypeUpdateModel>
    suspend fun InsertAsync(model: SystemDescRealestateSellerTypeInsertModel): Result<SystemDescRealestateSellerTypeInsertModel>
    suspend fun UpdateAsync(model: SystemDescRealestateSellerTypeUpdateModel): Result<SystemDescRealestateSellerTypeUpdateModel>
    suspend fun DeleteAsync(systemDescRealestateSellerTypeId: Int): Result<Unit>
}