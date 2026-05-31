package com.homedesk.tv

import android.app.Service
import android.content.Intent
import android.os.IBinder
import io.ktor.server.engine.*
import io.ktor.server.cio.*
import io.ktor.server.routing.*
import io.ktor.server.websocket.*
import io.ktor.websocket.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class WebSocketServerService : Service() {

    override fun onCreate() {
        super.onCreate()
        // Démarrage du serveur Ktor
        CoroutineScope(Dispatchers.IO).launch {
            embeddedServer(CIO, port = 8080) {
                install(WebSockets)
                routing {
                    webSocket("/control") {
                        for (frame in incoming) {
                            if (frame is Frame.Text) {
                                val jsonCommand = frame.readText()
                                // Logique : Envoyer cette commande vers l'AccessibilityService
                                println("Action reçue : $jsonCommand")
                            }
                        }
                    }
                }
            }.start(wait = true)
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
