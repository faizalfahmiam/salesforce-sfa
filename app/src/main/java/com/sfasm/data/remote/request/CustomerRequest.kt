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

data class NewCustomerRequest (
    @SerializedName("check_is_exists")
    @Expose
    var checkIsExists: Boolean? = null,

    @SerializedName("business_partner_no")
    @Expose
    var businessPartnerNo: String? = null,

    @SerializedName("name")
    @Expose
    var name: String? = null,

    @SerializedName("phone")
    @Expose
    var phone: String? = null,

    @SerializedName("email")
    @Expose
    var email: String? = null,

    @SerializedName("fax")
    @Expose
    var fax: String? = null,

    @SerializedName("website")
    @Expose
    var website: String? = null,

    @SerializedName("tax_id")
    @Expose
    var taxId: String? = null,

    @SerializedName("debit_limit")
    @Expose
    var debitLimit: Int? = null,

    @SerializedName("credit_limit")
    @Expose
    var creditLimit: Int? = null,

    @SerializedName("is_vendor")
    @Expose
    var isVendor: String? = null,

    @SerializedName("vendor_category_id")
    @Expose
    var vendorCategoryId: String? = null,

    @SerializedName("is_customer")
    @Expose
    var isCustomer: String? = null,

    @SerializedName("customer_category_id")
    @Expose
    var customerCategoryId: String? = null,

    @SerializedName("sales_area_id")
    @Expose
    var salesAreaId: String? = null,

    @SerializedName("customer_sell_price_level_id")
    @Expose
    var customerSellPriceLevelId: String? = null,

    @SerializedName("is_expedition")
    @Expose
    var isExpedition: Boolean? = null,

    @SerializedName("default_deadline")
    @Expose
    var defaultDeadline: Int? = null,

    @SerializedName("memo")
    @Expose
    var memo: String? = null,
    @SerializedName("category_id")
    @Expose
    var category_id: String? = null,
    @SerializedName("street")
    @Expose
    var street: String? = null,
    @SerializedName("longitude")
    @Expose
    var longitude: Double? = null,
    @SerializedName("latitude")
    @Expose
    var latitude: Double? = null
)