package com.travelgirls.android.businesslayer.Core.Interface

import com.travelgirls.android.businesslayer.Core.DTO.WholesaleHomepageFeaturedProductDTO
import com.travelgirls.android.businesslayer.Core.Util.Result

interface IWholesaleHomepageFeaturedProductRepository {
    suspend fun GetHomepageFeaturedProductsAsync(count: Int = 12): Result<List<WholesaleHomepageFeaturedProductDTO>>
}
