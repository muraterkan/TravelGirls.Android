package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.MemberLoginActivityDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IMemberLoginActivityRepository {

    suspend fun GetAccountLoginActivities(memberId: Int, count: Int): Result<List<MemberLoginActivityDTO>>
}