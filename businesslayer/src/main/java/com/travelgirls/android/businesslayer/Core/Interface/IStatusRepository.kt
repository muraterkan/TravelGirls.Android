package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.StatusOverviewDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IStatusRepository {

    suspend fun GetOverviewAsync(): Result<StatusOverviewDTO?>
}