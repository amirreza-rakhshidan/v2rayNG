package com.v2ray.ang.tracker

import org.json.JSONObject

object TrackerJson {

    fun encode(response: TrackerResponse): String {
        val json = JSONObject()

        json.put("command", response.command)
        json.put("status", response.status)
        json.put("message", response.message)

        return json.toString()
    }

    fun decodeCommand(message: String): TrackerCommand? {
        return try {
            val json = JSONObject(message)
            val commandText = json.optString("command", "")

            TrackerCommand.from(commandText)

        } catch (e: Exception) {
            null
        }
    }
}