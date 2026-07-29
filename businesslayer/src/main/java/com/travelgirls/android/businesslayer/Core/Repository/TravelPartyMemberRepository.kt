package com.travelgirls.android.businesslayer.Core.Repository

import com.travelgirls.android.businesslayer.Core.DTO.TravelPartyMemberDTO
import com.travelgirls.android.businesslayer.Core.Interface.ITravelPartyMemberRepository
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.TravelPartyMemberInsertModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.TravelPartyMemberUpdateModel
import com.travelgirls.android.businesslayer.Core.Network.ApiClient
import com.travelgirls.android.businesslayer.Core.Network.ApiRoutes
import com.travelgirls.android.businesslayer.Core.Util.Result

class TravelPartyMemberRepository(private val apiClient: ApiClient = ApiClient) : ITravelPartyMemberRepository {

    override suspend fun GetTravelPartyMembersAsync(count: Int): Result<List<TravelPartyMemberDTO>> {
        return apiClient.GetAsync(
            baseUrl = ApiRoutes.TRAVEL_GIRLS_BASE_URL,
            method = "GetTravelPartyMembersAsync",
            query = "count=$count"
        )
    }

    override suspend fun GetTravelPartyMemberByIdAsync(travelPartyMemberId: Int): Result<TravelPartyMemberUpdateModel?> {
        return apiClient.GetAsync(
            baseUrl = ApiRoutes.TRAVEL_GIRLS_BASE_URL,
            method = "GetTravelPartyMemberByIdAsync",
            query = "travelPartyMemberId=$travelPartyMemberId"
        )
    }

    override suspend fun GetTravelPartyMemberByIdExtendedAsync(travelPartyMemberId: Int): Result<TravelPartyMemberDTO?> {
        return apiClient.GetAsync(
            baseUrl = ApiRoutes.TRAVEL_GIRLS_BASE_URL,
            method = "GetTravelPartyMemberByIdExtendedAsync",
            query = "travelPartyMemberId=$travelPartyMemberId"
        )
    }

    override suspend fun InsertAsync(model: TravelPartyMemberInsertModel): Result<Unit> {
        return apiClient.PostAsync(
            baseUrl = ApiRoutes.TRAVEL_GIRLS_BASE_URL,
            method = "InsertTravelPartyMemberAsync",
            data = model
        )
    }

    override suspend fun UpdateAsync(model: TravelPartyMemberUpdateModel): Result<Unit> {
        return apiClient.PostAsync(
            baseUrl = ApiRoutes.TRAVEL_GIRLS_BASE_URL,
            method = "UpdateTravelPartyMemberAsync",
            data = model
        )
    }

    override suspend fun DeleteAsync(travelPartyMemberId: Int): Result<Unit> {
        return apiClient.DeleteAsync(
            baseUrl = ApiRoutes.TRAVEL_GIRLS_BASE_URL,
            method = "DeleteTravelPartyMemberAsync",
            query = "travelPartyMemberId=$travelPartyMemberId"
        )
    }
}