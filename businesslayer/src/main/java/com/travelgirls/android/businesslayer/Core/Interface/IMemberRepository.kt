package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.MemberDTO
import com.travelgirls.android.businesslayer.Core.Model.InsertModels.MemberInsertModel
import com.travelgirls.android.businesslayer.Core.Model.MemberRegisterModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.MemberUpdateAddressModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.MemberUpdateBirthDateModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.MemberUpdateGenderModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.MemberUpdateModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.MemberUpdateTcknModel
import com.travelgirls.android.businesslayer.Core.Util.Result
import com.travelgirls.android.businesslayer.Core.Model.ChangePasswordAsyncModel
import com.travelgirls.android.businesslayer.Core.Model.ChangeMailModel
import com.travelgirls.android.businesslayer.Core.Model.UpdateModels.MemberUpdateProfessionModel

interface IMemberRepository {

    suspend fun GetMemberListAsync(): Result<List<MemberDTO>>

    suspend fun GetMemberByIdAsync(languageId: Int, memberId: Int): Result<MemberUpdateModel?>

    suspend fun GetMemberByIdExtendedAsync(languageId: Int, memberId: Int): Result<MemberDTO?>

    suspend fun InsertAsync(model: MemberInsertModel): Result<Unit>

    suspend fun InsertAsync(languageId: Int, model: MemberRegisterModel): Result<MemberInsertModel>

    suspend fun UpdateAsync(model: MemberUpdateModel): Result<MemberUpdateModel>

    suspend fun MemberUpdateGenderAsync(model: MemberUpdateGenderModel): Result<MemberUpdateGenderModel>

    suspend fun MemberUpdateBirthDateAsync(model: MemberUpdateBirthDateModel): Result<MemberUpdateBirthDateModel>

    suspend fun MemberUpdateAddressAsync(model: MemberUpdateAddressModel): Result<MemberUpdateAddressModel>

    suspend fun MemberUpdateTcknAsync(model: MemberUpdateTcknModel): Result<MemberUpdateTcknModel>

    suspend fun MemberUpdateProfessionAsync(model: MemberUpdateProfessionModel): Result<MemberUpdateProfessionModel>

    suspend fun ChangePasswordAsync(languageId: Int, model: ChangePasswordAsyncModel): Result<Unit>

    suspend fun SendEmailChangingRequestAsync(model: ChangeMailModel): Result<ChangeMailModel>

    suspend fun DeleteAsync(memberId: Int): Result<Unit>
}