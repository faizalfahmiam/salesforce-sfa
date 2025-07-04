package com.sfasm.data.remote.response

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class ProductResponse (
    @SerializedName("links")
    var links: Links? = null,
    @SerializedName("meta")
    var meta: Meta? = null,
    @SerializedName("additional_content")
    var additionalContent: Any? = null,
    @SerializedName("content")
    var data: MutableList<Product>? = null
)
data class Product (
    @SerializedName("systemid")
    var systemid: String? = null,

    @SerializedName("code")
    var code: String? = null,

    @SerializedName("name")
    var name: String? = null,

    @SerializedName("barcode")
    var barcode: String? = null,

    @SerializedName("brand_id")
    var brandId: String? = null,

    @SerializedName("brand_name")
    var brandName: String? = null,

    @SerializedName("categories")
    var categories: String? = null,

    @SerializedName("is_purchasable")
    var isPurchasable: Boolean? = null,

    @SerializedName("is_salable")
    var isSalable: Boolean? = null,

    @SerializedName("is_taxable")
    var isTaxable: Boolean? = null,

    @SerializedName("is_stockable")
    var isStockable: Boolean? = null,

    @SerializedName("is_minus_stock_allowed")
    var isMinusStockAllowed: Boolean? = null,

    @SerializedName("is_qc_required")
    var isQcRequired: Boolean? = null,

    @SerializedName("allow_over_order_qty_received")
    var allowOverOrderQtyReceived: Boolean? = null,

    @SerializedName("is_active")
    var isActive: Boolean? = null,

    @SerializedName("qty_on_hand")
    var qtyOnHand: Int? = null,

    @SerializedName("links")
    var links: List<Any>? = null)
data class Links (
    @SerializedName("first")
    var first: String? = null,
    @SerializedName("prev")
    var prev: String? = null,
    @SerializedName("self")
    var self: String? = null,
    @SerializedName("next")
    var next: String? = null,
    @SerializedName("last")
    var last: String? = null
)
data class Meta (
    @SerializedName("current_page")
    var currentPage: Int? = null,
    @SerializedName("last_page")
    var lastPage: Int? = null,
    @SerializedName("per_page")
    var perPage: Int? = null,
    @SerializedName("from")
    var from: Int? = null,
    @SerializedName("to")
    var to: Int? = null,
    @SerializedName("total")
    var total: Int? = null,
    @SerializedName("path")
    var path: String? = null
)

class SellPrice {
    @SerializedName("sell_price_level_id")
    @Expose
    var sellPriceLevelId: String? = null

    @SerializedName("sell_price_level_name")
    @Expose
    var sellPriceLevelName: String? = null

    @SerializedName("price")
    @Expose
    var price: Int? = null
}
class DetailProduct {
    @SerializedName("code")
    @Expose
    var code: String? = null

    @SerializedName("name")
    @Expose
    var name: String? = null

    @SerializedName("memo")
    @Expose
    var memo: String? = null

    @SerializedName("categories")
    @Expose
    var categories: List<Category>? = null

    @SerializedName("metric_conversions")
    @Expose
    var metricConversions: List<MetricConversion>? = null

    @SerializedName("systemid")
    @Expose
    var systemid: String? = null
}
class Category {
    @SerializedName("systemid")
    @Expose
    var systemid: String? = null

    @SerializedName("name")
    @Expose
    var name: String? = null
}
class AccountPairing {
    @SerializedName("systemid")
    @Expose
    var systemid: String? = null

    @SerializedName("name")
    @Expose
    var name: String? = null

    @SerializedName("account_id")
    @Expose
    var accountId: String? = null

    @SerializedName("account_code")
    @Expose
    var accountCode: String? = null

    @SerializedName("account_name")
    @Expose
    var accountName: String? = null

    @SerializedName("memo")
    @Expose
    var memo: Any? = null
}
class MetricConversion {
    @SerializedName("name")
    @Expose
    var name: String? = null

    @SerializedName("price")
    @Expose
    var price: Int? = null

    @SerializedName("systemid")
    @Expose
    var systemid: String? = null
}