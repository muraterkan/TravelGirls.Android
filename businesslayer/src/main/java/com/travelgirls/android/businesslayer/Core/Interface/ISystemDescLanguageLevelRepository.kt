package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescLanguageLevelDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescLanguageLevelRepository {

    
suspend fun GetSystemDescLanguageLevelsAsync(
        languageId: Int,
        count: Int
    ): Result<List<SystemDescLanguageLevelDTO>>

    suspend fun GetSystemDescLanguageLevelByIdExtendedAsync(
        languageLevelId: Int
    ): Result<SystemDescLanguageLevelDTO?>
}
