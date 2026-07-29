package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.MemberAgreementDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IMemberAgreementRepository {

    suspend fun GetLatestAccountAgreementAsync(memberId: Int): Result<MemberAgreementDTO?>
}