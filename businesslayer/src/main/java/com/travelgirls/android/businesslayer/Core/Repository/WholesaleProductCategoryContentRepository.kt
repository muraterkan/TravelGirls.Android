package com.travelgirls.android.businesslayer.Core.Repository

import com.travelgirls.android.businesslayer.Core.DTO.WholesaleProductCategoryContentDTO
import com.travelgirls.android.businesslayer.Core.Interface.IWholesaleProductCategoryContentRepository
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.WholesaleProductCategoryContentInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.WholesaleProductCategoryContentUpdateModel
import com.travelgirls.android.businesslayer.Core.Network.ApiClient
import com.travelgirls.android.businesslayer.Core.Network.ApiRoutes
import com.travelgirls.android.businesslayer.Core.Util.Result

class WholesaleProductCategoryContentRepository(
    private val apiClient: ApiClient = ApiClient
) : IWholesaleProductCategoryContentRepository {

    override suspend fun GetWholesaleProductCategoryContentListAsync(): Result<List<WholesaleProductCategoryContentDTO>> {
        return apiClient.GetAsync(
            baseUrl = ApiRoutes.RESOURCE_BASE_URL,
            method = "GetWholesaleProductCategoryContentListAsync"
        )
    }

    override suspend fun GetWholesaleProductCategoryContentByIdAsync(
        wholesaleProductCategoryContentId: Int
    ): Result<WholesaleProductCategoryContentUpdateModel?> {
        return apiClient.GetAsync(
            baseUrl = ApiRoutes.RESOURCE_BASE_URL,
            method = "GetWholesaleProductCategoryContentByIdAsync",
            query = "wholesaleProductCategoryContentId=$wholesaleProductCategoryContentId"
        )
    }

    override suspend fun GetWholesaleProductCategoryContentByIdExtendedAsync(
        wholesaleProductCategoryContentId: Int
    ): Result<WholesaleProductCategoryContentDTO?> {
        return apiClient.GetAsync(
            baseUrl = ApiRoutes.RESOURCE_BASE_URL,
            method = "GetWholesaleProductCategoryContentByIdExtendedAsync",
            query = "wholesaleProductCategoryContentId=$wholesaleProductCategoryContentId"
        )
    }

    override suspend fun InsertAsync(
        model: WholesaleProductCategoryContentInsertModel
    ): Result<Unit> {
        return apiClient.PostAsync(
            baseUrl = ApiRoutes.RESOURCE_BASE_URL,
            method = "InsertAsync",
            data = model
        )
    }

    override suspend fun UpdateAsync(
        model: WholesaleProductCategoryContentUpdateModel
    ): Result<Unit> {
        return apiClient.PostAsync(
            baseUrl = ApiRoutes.RESOURCE_BASE_URL,
            method = "UpdateAsync",
            data = model
        )
    }

    override suspend fun DeleteAsync(
        wholesaleProductCategoryContentId: Int
    ): Result<Unit> {
        return apiClient.DeleteAsync(
            baseUrl = ApiRoutes.RESOURCE_BASE_URL,
            method = "DeleteAsync",
            query = "wholesaleProductCategoryContentId=$wholesaleProductCategoryContentId"
        )
    }
}