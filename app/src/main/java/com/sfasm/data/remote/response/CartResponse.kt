package com.sfasm.data.remote.response

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class Cart {
    @SerializedName("systemid")
    @Expose
    var systemid: String? = null

    @SerializedName("item_id")
    @Expose
    var itemId: String? = null

    @SerializedName("item_name")
    @Expose
    var itemName: String? = null

    @SerializedName("qty")
    @Expose
    var qty: Int? = null

    @SerializedName("metric_id")
    @Expose
    var metricId: String? = null

    @SerializedName("metric_name")
    @Expose
    var metricName: String? = null

    @SerializedName("price")
    @Expose
    var price: Int? = null

    @SerializedName("created_at")
    @Expose
    var createdAt: String? = null

    @SerializedName("updated_at")
    @Expose
    var updatedAt: String? = null

    var isSelected: Boolean = false
}
