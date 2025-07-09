package com.sfasm.data.remote.response
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
data class SalesQuoteResponse (
    @SerializedName("links")
    var links: Links? = null,
    @SerializedName("meta")
    var meta: Meta? = null,
    @SerializedName("additional_content")
    var additionalContent: Any? = null,
    @SerializedName("content")
    var SalesQuotes: MutableList<SalesQuote>? = null
)
class SalesQuote {
    @SerializedName("systemid")
    @Expose
    var systemid: String? = null

    @SerializedName("doc_no")
    @Expose
    var docNo: String? = null

    @SerializedName("customer_id")
    @Expose
    var customerId: String? = null

    @SerializedName("customer_name")
    @Expose
    var customerName: String? = null

    @SerializedName("status")
    @Expose
    var status: Int? = null

    @SerializedName("status_memo")
    @Expose
    var statusMemo: String? = null

    @SerializedName("action_at")
    @Expose
    var actionAt: String? = null

    @SerializedName("action_by_employee_id")
    @Expose
    var actionByEmployeeId: String? = null

    @SerializedName("action_by_employee_first_name")
    @Expose
    var actionByEmployeeFirstName: String? = null

    @SerializedName("action_by_employee_middle_name")
    @Expose
    var actionByEmployeeMiddleName: String? = null

    @SerializedName("action_by_employee_last_name")
    @Expose
    var actionByEmployeeLastName: String? = null

    @SerializedName("grand_total")
    @Expose
    var grandTotal: String? = null

    @SerializedName("items")
    @Expose
    var items: List<Item>? = null
}
class Item {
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

    @SerializedName("unit_price")
    @Expose
    var unitPrice: Int? = null

    @SerializedName("metric_id")
    @Expose
    var metricId: String? = null

    @SerializedName("metric_name")
    @Expose
    var metricName: String? = null

    @SerializedName("sort_order")
    @Expose
    var sortOrder: Int? = null

    @SerializedName("total")
    @Expose
    var total: Int? = null
}