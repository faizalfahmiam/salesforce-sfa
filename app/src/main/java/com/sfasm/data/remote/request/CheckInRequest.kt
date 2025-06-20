package com.sfasm.data.remote.request

import com.google.gson.annotations.Expose

import com.google.gson.annotations.SerializedName


data class CheckInRequest (
    @SerializedName("note")
    @Expose
    var note: String? = null,

    @SerializedName("latitude")
    @Expose
    var latitude: Double? = null,

    @SerializedName("longitude")
    @Expose
    var longitude: Double? = null,
)
