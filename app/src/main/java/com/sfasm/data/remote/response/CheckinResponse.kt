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

    @SerializedName("customer_name")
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

// import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
// import com.fasterxml.jackson.annotation.JsonProperty; // version 2.11.1
/* ObjectMapper om = new ObjectMapper();
Root root = om.readValue(myJsonString, Root.class); */


class DetailCheckIn {
    @SerializedName("name")
    var name: String? = null

    @SerializedName("street")
    var street: String? = null

    @SerializedName("latitude")
    var latitude = 0

    @SerializedName("longitude")
    var longitude = 0

    @SerializedName("systemid")
    var systemid: String? = null

    @SerializedName("sales_area_id")
    var sales_area_id: String? = null

    @SerializedName("sales_area_name")
    var sales_area_name: String? = null
    @SerializedName("check_in")
    var check_in: CheckIn? = null
}




