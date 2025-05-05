package com.sfasm.base

import com.google.gson.annotations.SerializedName

data class ResponseHandler(
    @SerializedName("message")
    var message: Int
)