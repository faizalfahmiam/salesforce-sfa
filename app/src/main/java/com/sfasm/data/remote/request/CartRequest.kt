package com.sfasm.data.remote.request

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName


data class CartRequest (
    @SerializedName("item_id")
    @Expose
    var itemId: String? = null,

    @SerializedName("qty")
    @Expose
    var qty: Int? = null,

    @SerializedName("metric_id")
    @Expose
    var metricId: String? = null,

    @SerializedName("price")
    @Expose
    var price: Int? = null
)

data class qtyCartRequest (
    @SerializedName("qty")
    @Expose
    var qty: Int? = null
)
