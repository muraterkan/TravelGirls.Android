package com.travelgirls.android.businesslayer.Core.Repository

import com.travelgirls.android.businesslayer.Core.DTO.ReviewDTO
import com.travelgirls.android.businesslayer.Core.Interface.IReviewRepository
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.ReviewInsertModel
import com.travelgirls.android.businesslayer.Core.Network.ApiClient
import com.travelgirls.android.businesslayer.Core.Network.ApiRoutes
import com.travelgirls.android.businesslayer.Core.Util.PaginatedList
import com.travelgirls.android.businesslayer.Core.Util.Result

class ReviewRepository(
    private val apiClient: ApiClient = ApiClient
) : IReviewRepository {

    override suspend fun GetReviewsAsync(sourceType: String, sourceId: Int, variantId: Int, page: Int, pageSize: Int): Result<PaginatedList<ReviewDTO>> {
        return apiClient.GetAsync(
            baseUrl = ApiRoutes.COMMERCE_SUPPORT_REVIEW_BASE_URL,
            method = "GetReviewsAsync",
            query = "sourceType=$sourceType&sourceId=$sourceId&variantId=$variantId&page=$page&pageSize=$pageSize"
        )
    }

    override suspend fun GetMemberReviewsAsync(memberId: Int, count: Int): Result<List<ReviewDTO>> {
        return apiClient.GetAsync(
            baseUrl = ApiRoutes.COMMERCE_SUPPORT_REVIEW_BASE_URL,
            method = "GetMemberReviewsAsync",
            query = "memberId=$memberId&count=$count"
        )
    }

    override suspend fun InsertAsync(insertModel: ReviewInsertModel): Result<Unit> {
        return apiClient.PostAsync(
            baseUrl = ApiRoutes.COMMERCE_SUPPORT_REVIEW_BASE_URL,
            method = "Insert",
            data = insertModel
        )
    }
}