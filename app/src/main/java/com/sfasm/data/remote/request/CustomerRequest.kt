package com.sfasm.data.remote.request

import com.google.gson.annotations.Expose

import com.google.gson.annotations.SerializedName


data class CustomerRequest (
    @SerializedName("code")
    @Expose
    var code: String? = null,

    @SerializedName("name")
    @Expose
    var name: String? = null,

    @SerializedName("barcode")
    @Expose
    var barcode: String? = null,

    @SerializedName("brand_id")
    @Expose
    var brandId: List<String>? = null,

    @SerializedName("product_category_id")
    @Expose
    var productCategoryId: List<String>? = null,

    @SerializedName("is_purchasable")
    @Expose
    var isPurchasable: Boolean? = null,

    @SerializedName("is_salable")
    @Expose
    var isSalable: Boolean? = null,

    @SerializedName("is_taxable")
    @Expose
    var isTaxable: Boolean? = null,

    @SerializedName("is_active")
    @Expose
    var isActive: Boolean? = null
)