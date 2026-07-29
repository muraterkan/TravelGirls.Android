package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.AddressCountryDepartmentDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.AddressCountryDepartmentInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.AddressCountryDepartmentUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IAddressCountryDepartmentRepository {
    suspend fun GetAddressCountryDepartmentsAsync(countryId: Int, countryStateId: Int, count: Int): Result<List<AddressCountryDepartmentDTO>>
    suspend fun GetAddressCountryDepartmentListAsync(): Result<List<AddressCountryDepartmentDTO>>
    suspend fun GetAddressCountryDepartmentByIdAsync(addressCountryDepartmentId: Int): Result<AddressCountryDepartmentUpdateModel?>
    suspend fun GetAddressCountryDepartmentByIdExtendedAsync(addressCountryDepartmentId: Int): Result<AddressCountryDepartmentDTO?>
    suspend fun InsertAsync(model: AddressCountryDepartmentInsertModel): Result<Unit>
    suspend fun UpdateAsync(model: AddressCountryDepartmentUpdateModel): Result<Unit>
    suspend fun DeleteAsync(addressCountryDepartmentId: Int): Result<Unit>
}