package com.v2ray.ang.tracker

class TrackerClient {

    private val trackerSocket = TrackerSocket()
    private val commandHandler = TrackerCommandHandler()

    suspend fun start(host: String, port: Int) {

        try {
            trackerSocket.connect(host, port)

            while (true) {

                val received = trackerSocket.receive()
                    ?: break

                val command = TrackerJson.decodeCommand(received)

                val response = commandHandler.handle(command)

                val json = TrackerJson.encode(response)

                trackerSocket.send(json)

                if (command == TrackerCommand.EXIT) {
                    break
                }
            }

        } finally {
            trackerSocket.disconnect()
        }
    }
}