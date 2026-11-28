package com.v2ray.ang.tracker

data class TrackerResponse(
    val command: String,
    val status: String,
    val message: String? = null
)