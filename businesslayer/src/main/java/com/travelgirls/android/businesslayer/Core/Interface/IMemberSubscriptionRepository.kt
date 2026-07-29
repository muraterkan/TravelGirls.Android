package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.MemberSubscriptionDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IMemberSubscriptionRepository {

    suspend fun GetAccountSubscriptionsAsync(memberId: Int, count: Int = 100): Result<List<MemberSubscriptionDTO>>

    suspend fun GetAccountSubscriptionByIdExtendedAsync(memberId: Int, memberSubscriptionId: Int): Result<MemberSubscriptionDTO?>
}