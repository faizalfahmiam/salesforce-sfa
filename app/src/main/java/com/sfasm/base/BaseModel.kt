package com.sfasm.base

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName


data class BaseModel <T>(
    @SerializedName("status")
    @Expose
    var status: String? = null,

    @SerializedName("code")
    @Expose
    var code: Int? = null,

    @SerializedName("message")
    @Expose
    var message: String? = null,

    @SerializedName("data")
    @Expose
    var data: T? = null
)