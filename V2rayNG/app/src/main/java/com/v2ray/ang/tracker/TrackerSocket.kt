package com.v2ray.ang.tracker

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.InetSocketAddress
import java.net.Socket
import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.nio.charset.StandardCharsets

class TrackerSocket {

    private var socket: Socket? = null
    private var reader: BufferedReader? = null
    private var writer: BufferedWriter? = null

    suspend fun connect(host: String, port: Int) {
        withContext(Dispatchers.IO) {

            disconnectInternal()

            val newSocket = Socket()

            try {
                newSocket.tcpNoDelay = true

                newSocket.connect(
                    InetSocketAddress(host, port),
                    5000
                )

                val newReader = BufferedReader(
                    InputStreamReader(
                        newSocket.getInputStream(),
                        StandardCharsets.UTF_8
                    )
                )

                val newWriter = BufferedWriter(
                    OutputStreamWriter(
                        newSocket.getOutputStream(),
                        StandardCharsets.UTF_8
                    )
                )

                socket = newSocket
                reader = newReader
                writer = newWriter

            } catch (e: Exception) {
                runCatching { newSocket.close() }

                socket = null
                reader = null
                writer = null

                throw e
            }
        }
    }

    suspend fun send(message: String) {
        withContext(Dispatchers.IO) {

            val output = writer
                ?: throw IllegalStateException("Socket is not connected")

            output.write(message)
            output.newLine()
            output.flush()
        }
    }

    suspend fun receive(): String? {
        return withContext(Dispatchers.IO) {

            val input = reader
                ?: throw IllegalStateException("Socket is not connected")

            input.readLine()
        }
    }

    suspend fun disconnect() {
        withContext(Dispatchers.IO) {
            disconnectInternal()
        }
    }

    private fun disconnectInternal() {
        runCatching { socket?.close() }

        reader = null
        writer = null
        socket = null
    }
}