package com.travelgirls.android.Application.Areas.b2b.Controllers

import com.travelgirls.android.businesslayer.Core.Util.Result

interface IB2BDefaultRepository {

    suspend fun GetAsync(
        actionName: String,
        parameters: Map<String, Any?> = emptyMap()
    ): Result<Any?>

    suspend fun PostAsync(
        actionName: String,
        body: Any? = null
    ): Result<Any?>
}

