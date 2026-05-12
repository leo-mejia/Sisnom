package com.sisnom.ui.activity

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.widget.*
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.navigation.NavigationView
import com.sisnom.R
import com.sisnom.data.api.RetrofitClient
import com.sisnom.data.local.PreferencesManager
import com.sisnom.domain.repository.UserRepositoryImpl
import com.sisnom.domain.repository.RequestRepositoryImpl
import com.sisnom.domain.repository.AttendanceRepositoryImpl
import com.sisnom.presentation.factory.UserViewModelFactory
import com.sisnom.presentation.factory.RequestViewModelFactory
import com.sisnom.presentation.factory.AttendanceViewModelFactory
import com.sisnom.presentation.viewmodel.UserViewModel
import com.sisnom.presentation.viewmodel.RequestViewModel
import com.sisnom.presentation.viewmodel.AttendanceViewModel

class DashboardActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var preferencesManager: PreferencesManager
    private lateinit var userRole: String
    private lateinit var contentLayout: LinearLayout
    private lateinit var navView: NavigationView
    
    private lateinit var userViewModel: UserViewModel
    private lateinit var requestViewModel: RequestViewModel
    private lateinit var attendanceViewModel: AttendanceViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        preferencesManager = PreferencesManager(this)
        userRole = intent.getStringExtra("role") ?: preferencesManager.getRole() ?: "empleado"

        setupViewModels()

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        drawerLayout = findViewById(R.id.drawer_layout)
        navView = findViewById(R.id.nav_view)
        navView.setNavigationItemSelectedListener(this)

        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.navigation_drawer_open, R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        contentLayout = findViewById(R.id.content_layout)

        // Configurar botón de Cerrar Sesión inferior
        findViewById<LinearLayout>(R.id.nav_logout_container).setOnClickListener {
            logout()
        }

        // Iniciar en la sección de Inicio
        navView.setCheckedItem(R.id.nav_inicio)
        switchSection(R.id.nav_inicio)
        
        setupObservers()

        // Cargar perfil real
        userViewModel.getProfile()

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    private fun setupViewModels() {
        val apiService = RetrofitClient.getApiService(this)
        userViewModel = ViewModelProvider(this, UserViewModelFactory(UserRepositoryImpl(apiService)))[UserViewModel::class.java]
        requestViewModel = ViewModelProvider(this, RequestViewModelFactory(RequestRepositoryImpl(apiService)))[RequestViewModel::class.java]
        attendanceViewModel = ViewModelProvider(this, AttendanceViewModelFactory(AttendanceRepositoryImpl(apiService)))[AttendanceViewModel::class.java]
    }

    private fun setupObservers() {
        userViewModel.profileData.observe(this) { user ->
            if (navView.checkedItem?.itemId == R.id.nav_inicio) {
                updateProfileUI(user)
            }
            updateNavHeaderUI(user)
        }
    }

    private fun updateNavHeaderUI(user: com.sisnom.data.model.User) {
        val headerView = navView.getHeaderView(0)
        headerView.findViewById<TextView>(R.id.nav_user_name).text = "${user.nombres} ${user.apellidos}"
        headerView.findViewById<TextView>(R.id.nav_user_role).text = user.rol.replaceFirstChar { it.uppercase() }
        headerView.findViewById<TextView>(R.id.nav_user_avatar).text = if (user.nombres.isNotEmpty()) user.nombres.take(1).uppercase() + user.apellidos.take(1).uppercase() else "JP"
    }

    private fun switchSection(itemId: Int) {
        contentLayout.removeAllViews()
        val inflater = LayoutInflater.from(this)
        
        val layoutRes = when (itemId) {
            R.id.nav_inicio -> R.layout.layout_dashboard_home
            R.id.nav_nomina -> R.layout.layout_dashboard_payroll
            R.id.nav_solicitudes -> R.layout.layout_dashboard_requests
            R.id.nav_asistencia -> R.layout.layout_dashboard_attendance
            R.id.nav_notificaciones -> R.layout.layout_dashboard_notifications
            R.id.nav_soporte -> R.layout.layout_dashboard_support
            else -> R.layout.layout_dashboard_home
        }
        
        val view = inflater.inflate(layoutRes, contentLayout, false)
        contentLayout.addView(view)

        when (itemId) {
            R.id.nav_inicio -> userViewModel.profileData.value?.let { updateProfileUI(it) }
            R.id.nav_solicitudes -> requestViewModel.getMyRequests()
            R.id.nav_asistencia -> attendanceViewModel.getMyAttendance()
        }
    }

    private fun updateProfileUI(user: com.sisnom.data.model.User) {
        contentLayout.findViewById<TextView>(R.id.tv_profile_name)?.text = user.nombres
        contentLayout.findViewById<TextView>(R.id.tv_profile_lastname)?.text = user.apellidos
        contentLayout.findViewById<TextView>(R.id.tv_profile_email)?.text = user.email
        contentLayout.findViewById<TextView>(R.id.tv_profile_job)?.text = user.cargo
        contentLayout.findViewById<TextView>(R.id.tv_profile_dept)?.text = user.departamento
        contentLayout.findViewById<TextView>(R.id.tv_profile_phone)?.text = if(user.telefono.isNotEmpty()) user.telefono else "No reg."
        contentLayout.findViewById<TextView>(R.id.tv_profile_address)?.text = if(user.direccion.isNotEmpty()) user.direccion else "No reg."
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        switchSection(item.itemId)
        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    private fun logout() {
        preferencesManager.clearAllData()
        startActivity(Intent(this, LoginActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        })
        finish()
    }
}
