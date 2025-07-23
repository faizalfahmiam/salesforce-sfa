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
    @SerializedName("content")
    var data:  MutableList<Customer>? = null
)
data class NewCustomersResponse (
    @SerializedName("links")
    var links: Links? = null,
    @SerializedName("meta")
    var meta: Meta? = null,
    @SerializedName("additional_content")
    var additionalContent: Any? = null,
    @SerializedName("content")
    var content: MutableList<Customer>? = null
)
data class ContentCustomerResponse (
    @SerializedName("content")
    var content: MutableList<Customer>? = null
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
    @SerializedName("status_approval")
    @Expose
    var statusApproval: Int? = null,

    @SerializedName("status_memo")
    @Expose
    var statusApprovalMemo: String? = null,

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
data class DetailCustomer (
    @SerializedName("name")
    @Expose
    var name: String? = null,

    @SerializedName("address")
    @Expose
    var address: String? = null,
    @SerializedName("phone")
    @Expose
    var phone: String? = null,

    @SerializedName("email")
    @Expose
    var email: String? = null,

    @SerializedName("memo")
    @Expose
    var memo: String? = null,

    @SerializedName("street")
    @Expose
    var street: String? = null,

    @SerializedName("longitude")
    @Expose
    var longitude: Double? = null,

    @SerializedName("latitude")
    @Expose
    var latitude: Double? = null,

    @SerializedName("systemid")
    @Expose
    var systemid: String? = null,

    @SerializedName("tax_id")
    @Expose
    var taxId: String? = null,

    @SerializedName("category_id")
    @Expose
    var categoryId: String? = null,

    @SerializedName("category_name")
    @Expose
    var categoryName: String? = null,

    @SerializedName("contact_person_first_name")
    @Expose
    var contactPersonFirstName: Any? = null,

    @SerializedName("contact_person_last_name")
    @Expose
    var contactPersonLastName: Any? = null,

    @SerializedName("contact_person_phone")
    @Expose
    var contactPersonPhone: Any? = null,

    @SerializedName("input_by_employee_id")
    @Expose
    var inputByEmployeeId: String? = null,

    @SerializedName("input_by_employee_first_name")
    @Expose
    var inputByEmployeeFirstName: String? = null,

    @SerializedName("input_by_employee_middle_name")
    @Expose
    var inputByEmployeeMiddleName: Any? = null,

    @SerializedName("input_by_employee_last_name")
    @Expose
    var inputByEmployeeLastName: Any? = null,

    @SerializedName("status_approval")
    @Expose
    var statusApproval: Int? = null,

    @SerializedName("status_approval_memo")
    @Expose
    var statusApprovalMemo: String? = null,

    @SerializedName("status_void")
    @Expose
    var statusVoid: Int? = null,

    @SerializedName("status_void_memo")
    @Expose
    var statusVoidMemo: String? = null,

    @SerializedName("credit_limit")
    @Expose
    var creditLimit: Double? = null,

    @SerializedName("credit_used")
    @Expose
    var creditUsed: Double? = null
)