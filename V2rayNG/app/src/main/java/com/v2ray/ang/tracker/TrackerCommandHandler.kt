package com.v2ray.ang.tracker

class TrackerCommandHandler {

    fun handle(command: TrackerCommand?): TrackerResponse {

        return when (command) {

            TrackerCommand.LOCATION -> {
                TrackerResponse(
                    command = "location",
                    status = "pending",
                    message = "Location request received"
                )
            }

            TrackerCommand.STATUS -> {
                TrackerResponse(
                    command = "status",
                    status = "pending",
                    message = "Status request received"
                )
            }

            TrackerCommand.BATTERY -> {
                TrackerResponse(
                    command = "battery",
                    status = "pending",
                    message = "Battery request received"
                )
            }

            TrackerCommand.EXIT -> {
                TrackerResponse(
                    command = "exit",
                    status = "success",
                    message = "Exit request received"
                )
            }

            null -> {
                TrackerResponse(
                    command = "unknown",
                    status = "error",
                    message = "Invalid JSON or unknown command"
                )
            }
        }
    }
}