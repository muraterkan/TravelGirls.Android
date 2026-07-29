package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.PropertyHouseholdDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.PropertyHouseholdInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.PropertyHouseholdUpdateModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IPropertyHouseholdRepository {

    suspend fun GetPropertyHouseholdsAsync(
        count: Int
    ): Result<List<PropertyHouseholdDTO>>

    suspend fun GetPropertyHouseholdsByPropertyIdAsync(
        propertyId: Int,
        count: Int
    ): Result<List<PropertyHouseholdDTO>>

    suspend fun GetPropertyHouseholdByIdAsync(
        propertyHouseholdId: Int
    ): Result<PropertyHouseholdUpdateModel?>

    suspend fun GetPropertyHouseholdByIdExtendedAsync(
        propertyHouseholdId: Int
    ): Result<PropertyHouseholdDTO?>

    suspend fun InsertAsync(
        model: PropertyHouseholdInsertModel
    ): Result<Unit>

    suspend fun UpdateAsync(
        model: PropertyHouseholdUpdateModel
    ): Result<Unit>

    suspend fun DeleteAsync(
        propertyHouseholdId: Int
    ): Result<Unit>
}