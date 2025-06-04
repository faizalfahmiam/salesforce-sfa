package com.sfasm.data.remote.response

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
data class NewCustomerResponse (
    @SerializedName("message")
    var message: String? = null
)
data class CustomerResponse (
    @SerializedName("links")
    var links: Links? = null,
    @SerializedName("meta")
    var meta: Meta? = null,
    @SerializedName("additional_content")
    var additionalContent: Any? = null,
    @SerializedName("data")
    var data: MutableList<Customer>? = null
)
data class Customer (
    @SerializedName("systemid")
    var systemid: String? = null,

    @SerializedName("code")
    var code: String? = null,

    @SerializedName("name")
    var name: String? = null,
    @SerializedName("phone")
    var phone: String? = null,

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
    var links: List<Any>? = null
)
data class CustomerCategoryResponse (
    @SerializedName("data")
    var data: MutableList<CustomerCategory>? = null
)
data class CustomerCategory (
    @SerializedName("systemid")
    var systemid: String? = null,
    @SerializedName("name")
    var name: String? = null,
    @SerializedName("type")
    var type: Int? = null,
    @SerializedName("memo")
    var memo: String? = null
)