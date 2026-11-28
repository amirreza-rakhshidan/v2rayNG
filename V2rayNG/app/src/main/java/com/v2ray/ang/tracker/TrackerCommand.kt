package com.v2ray.ang.tracker

enum class TrackerCommand {
    LOCATION,
    STATUS,
    BATTERY,
    EXIT;

    companion object {
        fun from(value: String): TrackerCommand? {
            return when (value.trim().lowercase()) {
                "location" -> LOCATION
                "status" -> STATUS
                "battery" -> BATTERY
                "exit" -> EXIT
                else -> null
            }
        }
    }
}