package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescSmokingHabitDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescSmokingHabitRepository {

    suspend fun GetSmokingHabitsAsync(
        languageId: Int,
        count: Int
    ): Result<List<SystemDescSmokingHabitDTO>>
}
