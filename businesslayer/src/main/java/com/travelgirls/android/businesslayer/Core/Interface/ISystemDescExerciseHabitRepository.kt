package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.SystemDescExerciseHabitDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface ISystemDescExerciseHabitRepository {

    suspend fun GetExerciseHabitsAsync(languageId: Int, count: Int): Result<List<SystemDescExerciseHabitDTO>>
}
