package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.ProductHomepageSpecialContentDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IProductHomepageSpecialContentRepository {
    suspend fun GetHomepageSpecialContentsAsync(languageId: Int, count: Int = 5): Result<List<ProductHomepageSpecialContentDTO>>
}
