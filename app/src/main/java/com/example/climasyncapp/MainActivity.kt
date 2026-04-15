package com.example.climasyncapp

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothSocket
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.climasyncapp.screens.ClimaScreen
import com.example.climasyncapp.ui.theme.ClimaSyncAppTheme
import java.io.IOException
import java.util.UUID

class MainActivity : ComponentActivity() {
    private val myUUID : UUID = UUID.fromString("000000-0000-10000-212312")
    private var btSocket : BluetoothSocket? = null

    var temp : Double = 0.0
    var hum : Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClimaSyncAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ClimaScreen(
                        innerPadding = innerPadding,
                        onSpinClick = { valor ->
                            sendData(valor)
                        },
                        onDisconnect = {
                            sendData("0")
                            disconnectBT()
                        }
                    )
                }
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun connectBT(deviceName: String): Boolean {
        return try {
            val btManager = getSystemService(BluetoothManager::class.java)
            val btAdapter: BluetoothAdapter? = btManager?.adapter

            if (btAdapter == null) {
                Toast.makeText(this, "Bluetooth no disponible", Toast.LENGTH_SHORT).show()
                return false
            }

            val device = btAdapter.bondedDevices.firstOrNull { it.name == deviceName }
            if (device == null) {
                Toast.makeText(this, "Dispositivo $deviceName no encontrado. Emparéjalo primero.", Toast.LENGTH_LONG).show()
                return false
            }

            btSocket = device.createRfcommSocketToServiceRecord(myUUID)
            btSocket?.connect()
            Toast.makeText(this, "Conectado a $deviceName", Toast.LENGTH_SHORT).show()
            true
        } catch (e: IOException) {
            Toast.makeText(this, "Error al conectar: ${e.message}", Toast.LENGTH_LONG).show()
            btSocket = null
            false
        }
    }

    private fun disconnectBT() {
        try {
            btSocket?.close()
        } catch (_: IOException) { }
        btSocket = null
    }

    private fun sendData(value: String) {
        try {
            btSocket?.outputStream?.write(value.toByteArray())
        } catch (e: Exception) {
            Toast.makeText(this, "Error al enviar: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ClimaSyncAppTheme {
        Greeting("Android")
    }
}