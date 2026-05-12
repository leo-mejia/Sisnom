package com.sisnom.ui.activity

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.sisnom.R

class EmployeeManagementActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        
        val title = TextView(this).apply {
            text = "Gestión de Empleados"
            textSize = 20f
        }
        
        layout.addView(title)
        setContentView(layout)
    }
}

class EmployeeListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        
        val title = TextView(this).apply {
            text = "Lista de Empleados"
            textSize = 20f
        }
        
        layout.addView(title)
        setContentView(layout)
    }
}
