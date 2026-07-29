package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.MemberFollowedStoreDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.MemberFollowedStoreInsertModel
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IMemberFollowedStoreRepository {

    suspend fun GetAccountFollowedStores(memberId: Int, count: Int = 100): Result<List<MemberFollowedStoreDTO>>

    suspend fun InsertAccountFollowedStoreAsync(memberId: Int, model: MemberFollowedStoreInsertModel): Result<Unit>

    suspend fun DeleteAccountFollowedStoreAsync(memberId: Int, followedStoreId: Int): Result<Unit>
}