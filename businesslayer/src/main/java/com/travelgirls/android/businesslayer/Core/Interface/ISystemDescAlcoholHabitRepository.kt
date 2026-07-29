package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescAlcoholHabitDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescAlcoholHabitRepository {

    suspend fun GetAlcoholHabitsAsync(languageId: Int, count: Int): Result<List<SystemDescAlcoholHabitDTO>>
}
