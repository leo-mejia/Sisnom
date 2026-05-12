package com.sisnom.ui.activity

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.sisnom.R

class RequestsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        
        val title = TextView(this).apply {
            text = "Solicitudes Pendientes"
            textSize = 20f
        }
        
        layout.addView(title)
        setContentView(layout)
    }
}

class AttendanceActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        
        val title = TextView(this).apply {
            text = "Registro de Asistencia"
            textSize = 20f
        }
        
        layout.addView(title)
        setContentView(layout)
    }
}

class AttendanceListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        
        val title = TextView(this).apply {
            text = "Mi Asistencia"
            textSize = 20f
        }
        
        layout.addView(title)
        setContentView(layout)
    }
}

class MyRequestsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        
        val title = TextView(this).apply {
            text = "Mis Solicitudes"
            textSize = 20f
        }
        
        layout.addView(title)
        setContentView(layout)
    }
}
