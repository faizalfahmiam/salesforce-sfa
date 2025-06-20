package com.sfasm.data.remote.response

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName


class HomeResponse {
    @SerializedName("sfa_user")
    @Expose
    var sfaUser: SfaUser? = null

    @SerializedName("customer_assignments")
    @Expose
    var customerAssignment: MutableList<CustomerHome>? = null

    @SerializedName("totals")
    @Expose
    var totals: Totals? = null
}
class SfaUser {
    @SerializedName("systemid")
    @Expose
    var systemid: String? = null

    @SerializedName("username")
    @Expose
    var username: String? = null

    @SerializedName("first_name")
    @Expose
    var firstName: String? = null

    @SerializedName("middle_name")
    @Expose
    var middleName: String? = null

    @SerializedName("last_name")
    @Expose
    var lastName: String? = null

    @SerializedName("full_name")
    @Expose
    var fullName: String? = null
}
class Totals {
    @SerializedName("total_visit")
    @Expose
    var totalVisit: String? = null

    @SerializedName("total_order")
    @Expose
    var totalOrder: String? = null
}
class CustomerAssignment {
    @SerializedName("systemid")
    @Expose
    var systemid: String? = null

    @SerializedName("doc_no")
    @Expose
    var docNo: String? = null

    @SerializedName("visit_date")
    @Expose
    var visitDate: String? = null

    @SerializedName("customers")
    @Expose
    var customers: List<CustomerHome>? = null
}

class CustomerHome {
    @SerializedName("systemid")
    @Expose
    var systemid: String? = null

    @SerializedName("customer_name")
    @Expose
    var name: String? = null

    @SerializedName("customer_assignment_doc_no")
    @Expose
    var street: String? = null

    @SerializedName("sales_area_id")
    @Expose
    var salesAreaId: String? = null

    @SerializedName("sales_area_name")
    @Expose
    var salesAreaName: String? = null

    @SerializedName("latitude")
    @Expose
    var latitude: Int? = null

    @SerializedName("longitude")
    @Expose
    var longitude: Int? = null

    @SerializedName("is_visited")
    @Expose
    var isVisited: Boolean? = null
}