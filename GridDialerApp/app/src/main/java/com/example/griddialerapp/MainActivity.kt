package com.example.griddialerapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.net.Uri
import android.content.Intent
import android.widget.Button
import android.Manifest
import android.content.pm.PackageManager
import android.widget.ImageButton
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import org.json.JSONArray
import org.json.JSONObject
class MainActivity : AppCompatActivity() {
    private val REQ_CALL = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<ImageButton>(R.id.btn1).setOnClickListener {
            val number ="3209523072"
            val name = "Mamá"
            saveContact(name, number)
            callNumber(number)
        }
        findViewById<ImageButton>(R.id.btn2).setOnClickListener {
            val number ="3204996743"
            val name = "Papá"
            saveContact(name, number)
            callNumber(number)
        }
        findViewById<ImageButton>(R.id.btn3).setOnClickListener {
            val number ="3113507862"
            val name = "Amor"
            saveContact(name, number)
            callNumber(number)
        }
        findViewById<ImageButton>(R.id.btn4).setOnClickListener {
            val number ="125"
            val name = "Ambulancia"
            saveContact(name, number)
            callNumber(number)
        }
        findViewById<ImageButton>(R.id.btn5).setOnClickListener {
            val number ="132"
            val name = "Defensa Civil"
            saveContact(name, number)
            callNumber(number)
        }

        findViewById<ImageButton>(R.id.btn6).setOnClickListener {
            val number ="112"
            val name = "Policia Nacional"
            saveContact(name, number)
            callNumber(number)
        }

        findViewById<ImageButton>(R.id.btn7).setOnClickListener {
            val number ="119"
            val name = "Bomberos"
            saveContact(name, number)
            callNumber(number)
        }

        findViewById<ImageButton>(R.id.btn8).setOnClickListener {
            val number ="123"
            val name = "Emergencias"
            saveContact(name, number)
            callNumber(number)
        }

        findViewById<ImageButton>(R.id.btn9).setOnClickListener {
            val number ="192"
            val name = "Ministerio de Salud"
            saveContact(name, number)
            callNumber(number)
        }
        findViewById<ImageButton>(R.id.btn10).setOnClickListener {
            val number ="144"
            val name = "Cruz Roja"
            saveContact(name, number)
            callNumber(number)
        }
        findViewById<ImageButton>(R.id.btn11).setOnClickListener {
            val number ="018000 930 439"
            val name = "ICBF"
            saveContact(name, number)
            callNumber(number)
        }
        findViewById<ImageButton>(R.id.btn12).setOnClickListener {
            val number ="155"
            val name = "Apoyo a la Mujer"
            saveContact(name, number)
            callNumber(number)
        }
        findViewById<ImageButton>(R.id.btnRegistro).setOnClickListener {
            val history = loadContacts()
            if (history.isEmpty()) {
                android.widget.Toast.makeText(this, "No hay historial de llamadas", android.widget.Toast.LENGTH_SHORT).show()
            } else {
                val message = history.joinToString("\n") { "${it.first}: ${it.second}" }
                androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Historial de llamadas")
                    .setMessage(message)
                    .setPositiveButton("OK", null)
                    .show()
            }
        }

    }

    private fun callNumber(number: String) {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CALL_PHONE), REQ_CALL)
        } else {
            startActivity(Intent(Intent.ACTION_CALL, Uri.parse("tel:$number")))
        }
    }

    private val prefs by lazy { getSharedPreferences("grid_prefs", MODE_PRIVATE) }

    private fun saveContact(name: String, number: String) {
        val current = loadContacts().toMutableList()
        current.add(Pair(name, number))

        val jsonArray = JSONArray()
        current.forEach {
            val obj = JSONObject()
            obj.put("name", it.first)
            obj.put("number", it.second)
            jsonArray.put(obj)
        }
        prefs.edit().putString("contacts", jsonArray.toString()).apply()
    }
    private fun loadContacts(): List<Pair<String, String>> {
        val json = prefs.getString("contacts", "[]") ?: "[]"
        val arr = JSONArray(json)
        val list = mutableListOf<Pair<String,String>>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            val name = obj.getString("name")
            val number = obj.getString("number")
            list.add(Pair(name, number))
        }
        return list
    }
}