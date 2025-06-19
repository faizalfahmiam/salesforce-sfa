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
class CheckIn{
    @SerializedName("systemid")
    @Expose
    var systemid: String? = null

    @SerializedName("name")
    @Expose
    var name: String? = null

    @SerializedName("customer_id")
    @Expose
    var customerId: String? = null

    @SerializedName("visit_date")
    @Expose
    var visitDate: String? = null

    @SerializedName("latitude")
    @Expose
    var latitude: Int? = null

    @SerializedName("longitude")
    @Expose
    var longitude: Int? = null

    @SerializedName("check_in_date_time")
    @Expose
    var checkInDateTime: String? = null

    @SerializedName("selfie_url")
    @Expose
    var selfieUrl: String? = null
}