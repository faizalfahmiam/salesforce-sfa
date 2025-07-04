package com.sfasm.data.remote.response

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class CheckinResponse {
    @SerializedName("content")
    @Expose
    var content: List<CheckIn>? = null

    @SerializedName("links")
    @Expose
    var links: Links? = null

    @SerializedName("meta")
    @Expose
    var meta: Meta? = null

}
class CheckIn {
    @SerializedName("visited")
    @Expose
    var visited: Boolean? = null

    @SerializedName("systemid")
    @Expose
    var systemid: String? = null

    @SerializedName("customer_id")
    @Expose
    var customerId: String? = null

    @SerializedName("customer_name")
    @Expose
    var customerName: String? = null

    @SerializedName("customer_assignment_id")
    @Expose
    var customerAssignmentId: String? = null

    @SerializedName("customer_assignment_doc_no")
    @Expose
    var customerAssignmentDocNo: String? = null

    @SerializedName("visit_date")
    @Expose
    var visitDate: String? = null

    @SerializedName("is_visited")
    @Expose
    private var isVisited: Boolean? = null
}