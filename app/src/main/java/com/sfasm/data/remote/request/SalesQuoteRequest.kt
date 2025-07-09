package com.sfasm.data.remote.request

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class SalesQuoteRequest (
    @SerializedName("systemid")
    @Expose
    var systemid: String? = null,

    @SerializedName("doc_no")
    @Expose
    var docNo: String? = null,

    @SerializedName("customer_id")
    @Expose
    var customerId: String? = null,

    @SerializedName("items")
    @Expose
    var items: List<Item>? = null
)
data class Item (
    @SerializedName("item_id")
    @Expose
    var itemId: String? = null,

    @SerializedName("qty")
    @Expose
    var qty: Int? = null,

    @SerializedName("unit_price")
    @Expose
    var unitPrice: Int? = null,

    @SerializedName("metric_id")
    @Expose
    var metricId: String? = null,

    @SerializedName("sort_order")
    @Expose
    var sortOrder: Int? = null
)
data class SalsesQuotVoid(
    @SerializedName("void_reason")
    @Expose
    var void_reason: String? = null,
)