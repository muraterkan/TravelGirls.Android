package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescChildrenPreferenceDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescChildrenPreferenceRepository {

    suspend fun GetChildrenPreferencesAsync(languageId: Int, count: Int): Result<List<SystemDescChildrenPreferenceDTO>>
}
