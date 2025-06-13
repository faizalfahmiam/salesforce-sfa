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
class MetricConversion {
    @SerializedName("metric_id")
    @Expose
    var metricId: String? = null

    @SerializedName("metric_name")
    @Expose
    var metricName: String? = null

    @SerializedName("unit")
    @Expose
    var unit: Int? = null

    @SerializedName("barcode")
    @Expose
    var barcode: String? = null
}
class DetailProduct {
    @SerializedName("systemid")
    @Expose
    var systemid: String? = null

    @SerializedName("code")
    @Expose
    var code: String? = null

    @SerializedName("name")
    @Expose
    var name: String? = null

    @SerializedName("brand_id")
    @Expose
    var brandId: String? = null

    @SerializedName("brand_name")
    @Expose
    var brandName: String? = null

    @SerializedName("is_purchasable")
    @Expose
    var isPurchasable: Boolean? = null

    @SerializedName("is_salable")
    @Expose
    var isSalable: Boolean? = null

    @SerializedName("is_taxable")
    @Expose
    var isTaxable: Boolean? = null

    @SerializedName("is_active")
    @Expose
    var isActive: Boolean? = null

    @SerializedName("memo")
    @Expose
    var memo: String? = null

    @SerializedName("barcode")
    @Expose
    var barcode: String? = null

    @SerializedName("inventory_metric_id")
    @Expose
    var inventoryMetricId: String? = null

    @SerializedName("inventory_metric_name")
    @Expose
    var inventoryMetricName: String? = null

    @SerializedName("purchase_metric_id")
    @Expose
    var purchaseMetricId: String? = null

    @SerializedName("purchase_metric_name")
    @Expose
    var purchaseMetricName: String? = null

    @SerializedName("sales_metric_id")
    @Expose
    var salesMetricId: String? = null

    @SerializedName("sales_metric_name")
    @Expose
    var salesMetricName: String? = null

    @SerializedName("min_stock")
    @Expose
    var minStock: Int? = null

    @SerializedName("max_stock")
    @Expose
    var maxStock: Int? = null

    @SerializedName("is_stockable")
    @Expose
    var isStockable: Boolean? = null

    @SerializedName("is_minus_stock_allowed")
    @Expose
    var isMinusStockAllowed: Boolean? = null

    @SerializedName("is_qc_required")
    @Expose
    var isQcRequired: Boolean? = null

    @SerializedName("allow_over_order_qty_received")
    @Expose
    var allowOverOrderQtyReceived: Boolean? = null

    @SerializedName("categories")
    @Expose
    var categories: List<Category>? = null

    @SerializedName("metric_conversions")
    @Expose
    var metricConversions: List<MetricConversion>? = null

    @SerializedName("sell_prices")
    @Expose
    var sellPrices: List<SellPrice>? = null

    @SerializedName("substitution_items")
    @Expose
    var substitutionItems: List<Any>? = null

    @SerializedName("account_pairings")
    @Expose
    var accountPairings: List<AccountPairing>? = null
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