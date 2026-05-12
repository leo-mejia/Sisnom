# Sisnom Android App

Aplicación Android nativa para el Sistema de Nómina Empresarial Sisnom.

## Características

- ✅ Autenticación con JWT
- ✅ Múltiples roles (Admin, RRHH, Contador, Empleado)
- ✅ Dashboards personalizados por rol
- ✅ Gestión de perfil de usuario
- ✅ Gestión de empleados
- ✅ Solicitudes y asistencia
- ✅ Interfaz Material Design 3

## Requisitos

- Android Studio 2022.3 o superior
- Android SDK 34
- Mínimo API 24 (Android 7.0)
- Gradle 8.1.2

## Configuración

### 1. Cambiar URL del servidor

Editar `app/src/main/java/com/sisnom/data/api/RetrofitClient.kt`:

```kotlin
// Para emulador (por defecto)
private const val BASE_URL = "http://10.0.2.2:8080/api/"

// Para dispositivo real (cambiar IP)
// private const val BASE_URL = "http://192.168.x.x:8080/api/"
```

### 2. Compilar el proyecto

```bash
./gradlew build
```

### 3. Ejecutar en emulador

```bash
./gradlew installDebug
```

o usar Android Studio (Run > Run 'app')

## Estructura del Proyecto

```
app/src/
├── main/
│   ├── java/com/sisnom/
│   │   ├── data/
│   │   │   ├── api/          # Retrofit services
│   │   │   ├── local/        # SharedPreferences
│   │   │   └── model/        # Data classes
│   │   ├── domain/
│   │   │   └── repository/   # Repository implementations
│   │   ├── presentation/
│   │   │   ├── viewmodel/    # ViewModels
│   │   │   └── factory/      # ViewModel Factories
│   │   └── ui/
│   │       └── activity/     # Activities
│   └── res/
│       ├── layout/           # XML layouts
│       ├── values/           # Colors, strings, styles
│       ├── drawable/         # Drawables
│       ├── menu/             # Menus
│       └── xml/              # Network security config
└── test/
    └── java/                 # Unit tests
```

## Funcionalidades por Rol

### Admin
- Gestionar empleados
- Ver lista de empleados
- Actualizar estado de empleados
- Criar nuevos usuarios

### Recursos Humanos
- Ver solicitudes pendientes
- Aprobar/rechazar solicitudes
- Gestionar empleados
- Ver asistencia

### Contador
- Ver lista de empleados
- Consultar información de nómina
- Generar reportes

### Empleado
- Registrar entrada/salida
- Ver mi asistencia
- Crear solicitudes
- Ver mis solicitudes
- Actualizar perfil

## Endpoints utilizados

### Autenticación
- `POST /auth/login` - Iniciar sesión
- `POST /auth/registro` - Registrarse

### Perfil
- `GET /perfil` - Obtener perfil
- `POST /perfil` - Actualizar perfil
- `DELETE /perfil` - Desactivar cuenta

### Empleados
- `GET /empleados` - Listar empleados
- `PUT /empleados/{id}/estado` - Cambiar estado

### Solicitudes
- `GET /solicitudes/mis-solicitudes` - Mis solicitudes
- `POST /solicitudes` - Crear solicitud
- `GET /solicitudes/pendientes` - Solicitudes pendientes
- `PUT /solicitudes/{id}/estado` - Actualizar estado

### Asistencia
- `POST /asistencia/entrada` - Registrar entrada
- `POST /asistencia/salida/{id}` - Registrar salida
- `GET /asistencia/mi-asistencia` - Mi asistencia

## Dependencias principales

- Retrofit 2 - HTTP client
- OkHttp 3 - Network interceptors
- GSON - JSON serialization
- Room - Local database
- LiveData & ViewModel - Architecture components
- Coroutines - Async operations
- Glide - Image loading
- Material Components - UI components

## Notas de seguridad

⚠️ **IMPORTANTE PARA PRODUCCIÓN:**

1. Cambiar `BASE_URL` a la URL real del servidor
2. Generar nuevo `app.jwt.secret` en el backend
3. Usar HTTPS en lugar de HTTP
4. Configurar adecuadamente los certificados SSL
5. Usar ProGuard para ofuscación del código
6. Revisar permisos en `AndroidManifest.xml`

## Troubleshooting

### Error de conexión en emulador
- Asegurarse que el backend está en `http://10.0.2.2:8080`
- Verificar que el firewall permite conexiones
- Usar `adb devices -l` para verificar el emulador

### Error de token expirado
- El token se limpia automáticamente y se redirige al login
- Volver a iniciar sesión para obtener un nuevo token

## Compilación para Release

```bash
./gradlew assembleRelease
```

El APK estará en: `app/build/outputs/apk/release/app-release.apk`

## Soporte

Para reportar bugs o sugerencias, crear un issue en el repositorio.
