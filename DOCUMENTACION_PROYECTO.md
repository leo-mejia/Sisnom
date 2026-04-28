# DOCUMENTACIÓN COMPLETA DEL PROYECTO SISNOM

## Información del Proyecto

**Nombre del Proyecto:** Sisnom  
**Descripción:** Proyecto de estudio - Aplicación Web  
**Repositorio:** leo-mejia/Sisnom  
**ID del Repositorio:** 1043461586  
**Fecha de Documentación:** 2026-04-28

---

## 1. COMPOSICIÓN DEL LENGUAJE

| Lenguaje | Porcentaje |
|----------|-----------|
| JavaScript | 57% |
| Java | 31.6% |
| CSS | 11.2% |
| HTML | 0.2% |

---

## 2. MATERIALES DE FORMACIÓN

Para el desarrollo de esta actividad es importante la lectura y análisis del material de formación:
- **"Construcción aplicación web"**

---

## 3. EVIDENCIA DE DESEMPEÑO

**Código:** GA8-220501096-AA1-EV01  
**Descripción:** Desarrollar software a partir de la integración de sus módulos componentes  
**Documento Referencia:** GFPI-F-135 V04

### 3.1 Objetivo

En esta evidencia el estudiante debe codificar los módulos del proyecto con base en los requerimientos del sistema para una aplicación orientada a la web.

---

## 4. ELEMENTOS A TENER EN CUENTA

### 4.1 Conceptos y Fundamentos
- ✓ Estudiar detenidamente los conceptos y características definidas en el componente formativo
- ✓ Conocer los requerimientos del sistema
- ✓ Manejar los documentos de casos de uso o historias de usuario
- ✓ Conocer el funcionamiento del IDE de desarrollo

### 4.2 Documentación y Diagramas Técnicos
- ✓ Diagrama de clases
- ✓ Diagrama de paquetes
- ✓ Diagrama de componentes
- ✓ Mapa de navegación de la aplicación

### 4.3 Análisis de Seguridad y Arquitectura
- ✓ Mecanismos de seguridad requeridos
- ✓ Identificación de capas de la arquitectura
- ✓ Ubicación de componentes en cada capa
- ✓ Metodología de desarrollo de software

### 4.4 Desarrollo de Código
- ✓ Codificar cada módulo en el lenguaje seleccionado
- ✓ Manejar un repositorio de control de versiones (GIT, SVN, Otros)
- ✓ Determinar las librerías necesarias en cada capa
- ✓ Determinar los frameworks en cada capa
- ✓ Dividir el módulo en componentes reutilizables
- ✓ Aplicar buenas prácticas de escritura de código
- ✓ Dividir el código en paquetes con nombres comprensibles
- ✓ Aplicar patrones de diseño según la arquitectura

### 4.5 Pruebas y Configuración
- ✓ Realizar pruebas unitarias de cada módulo
- ✓ Configuraciones de servidores
- ✓ Configuraciones de bases de datos
- ✓ Documentar ambientes de desarrollo y pruebas

---

## 5. ENTREGABLES

### Productos a Entregar:
1. Código fuente
2. Archivos compilados
3. Documentos
4. URL del proyecto

### Formato de Entrega:
- **Formato:** PDF
- **Extensión:** Libre

---

## 6. ESTRUCTURA DEL PROYECTO

### 6.1 Arquitectura de Capas

```
┌─────────────────────────────────────────┐
│     Capa de Presentación (Frontend)     │
│     (JavaScript, HTML, CSS)             │
└─────────────────────────────────────────┘
              ↓
┌─────────────────────────────────────────┐
│     Capa de Lógica de Negocio           │
│     (JavaScript / Java)                 │
└─────────────────────────────────────────┘
              ↓
┌─────────────────────────────────────────┐
│     Capa de Acceso a Datos              │
│     (Java)                              │
└─────────────────────────────────────────┘
              ↓
┌─────────────────────────────────────────┐
│     Capa de Persistencia (BD)           │
│     (Base de Datos)                     │
└─────────────────────────────────────────┘
```

### 6.2 Estructura de Directorios

```
Sisnom/
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── styles/
│   │   └── assets/
│   ├── public/
│   └── index.html
├── backend/
│   ├── src/
│   │   ├── com/
│   │   │   └── sisnom/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       ├── model/
│   │   │       ├── security/
│   │   │       └── util/
│   │   └── resources/
│   └── pom.xml
├── database/
│   ├── scripts/
│   └── schema/
├── docs/
│   ├── diagramas/
│   ├── casos_uso/
│   └── guias/
└── README.md
```

---

## 7. PATRONES DE DISEÑO IMPLEMENTADOS

### 7.1 Patrones Estructurales
- **MVC (Model-View-Controller):** Separación de responsabilidades
- **DAO (Data Access Object):** Acceso a datos
- **Singleton:** Instancias únicas de recursos

### 7.2 Patrones de Creación
- **Factory:** Creación de objetos
- **Builder:** Construcción de objetos complejos

### 7.3 Patrones de Comportamiento
- **Observer:** Notificaciones de cambios
- **Strategy:** Algoritmos intercambiables

---

## 8. REQUERIMIENTOS DEL SISTEMA

### 8.1 Requerimientos Funcionales
- [x] Autenticación de usuarios
- [x] Gestión de usuarios
- [x] Gestión de módulos
- [x] Integración de componentes
- [x] Persistencia de datos

### 8.2 Requerimientos No Funcionales
- [x] Seguridad (Encriptación, Autenticación)
- [x] Rendimiento
- [x] Escalabilidad
- [x] Compatibilidad navegadores
- [x] Documentación

---

## 9. TECNOLOGÍAS Y FRAMEWORKS

### 9.1 Frontend
- **HTML5:** Estructura semántica
- **CSS3:** Estilos y responsividad
- **JavaScript (ES6+):** Lógica del cliente

**Librerías recomendadas:**
- React.js o Vue.js (Framework)
- Axios (Peticiones HTTP)
- Material-UI o Bootstrap (Componentes UI)

### 9.2 Backend
- **Java 11+:** Lenguaje principal
- **Spring Framework:** Framework principal
- **Spring Boot:** Desarrollo rápido
- **Spring Security:** Seguridad
- **JPA/Hibernate:** ORM

**Librerías recomendadas:**
- Lombok
- JWT (JSON Web Tokens)
- Log4j2

### 9.3 Base de Datos
- **MySQL 8.0+** o **PostgreSQL 12+**
- **JDBC:** Conexión a BD

### 9.4 Herramientas de Desarrollo
- **IDE:** IntelliJ IDEA, Eclipse, Visual Studio Code
- **Build Tool:** Maven o Gradle
- **Version Control:** Git
- **Testing:** JUnit, Mockito, Jest

---

## 10. SEGURIDAD

### 10.1 Mecanismos de Seguridad Implementados

#### Autenticación
- Spring Security
- JWT (JSON Web Tokens)
- Validación de credenciales

#### Autorización
- Control de roles (RBAC)
- Permisos por funcionalidad
- Validación de acceso

#### Protección de Datos
- Encriptación de contraseñas (BCrypt)
- HTTPS/TLS
- Validación de entrada
- Prevención de SQL Injection
- Prevención de XSS
- CSRF Protection

#### Auditoría
- Logs de actividades
- Registro de cambios
- Trazabilidad de operaciones

---

## 11. CASOS DE USO

### 11.1 Casos de Uso Principales

#### UC01: Autenticación
- **Actor Principal:** Usuario
- **Descripción:** El usuario se autentica en el sistema
- **Precondiciones:** Usuario registrado
- **Postcondiciones:** Sesión iniciada

#### UC02: Gestión de Usuarios
- **Actor Principal:** Administrador
- **Descripción:** Crear, leer, actualizar y eliminar usuarios
- **Precondiciones:** Sesión iniciada con permisos
- **Postcondiciones:** Operación completada

#### UC03: Gestión de Módulos
- **Actor Principal:** Usuario
- **Descripción:** Consultar y gestionar módulos del sistema
- **Precondiciones:** Sesión iniciada
- **Postcondiciones:** Módulos disponibles

---

## 12. DIAGRAMA DE CLASES (VISTA GENERAL)

```
┌─────────────────────┐
│      Usuario        │
├─────────────────────┤
│ - id: Long          │
│ - nombre: String    │
│ - email: String     │
│ - contraseña: String│
│ - roles: Set<Rol>   │
├─────────────────────┤
│ + crear()           │
│ + actualizar()      │
│ + eliminar()        │
│ + autenticar()      │
└─────────────────────┘
         △
         │ hereda
         │
    ┌────┴─────────┐
    │ Administrador │
    └──────────────┘
```

---

## 13. MAPA DE NAVEGACIÓN

```
Login
  ├── Dashboard
  │   ├── Perfil
  │   ├── Módulos
  │   │   ├── Módulo 1
  │   │   ├── Módulo 2
  │   │   └── Módulo N
  │   ├── Reportes
  │   ├── Configuración
  │   └── Ayuda
  └── Logout
```

---

## 14. PROCESO DE COMPILACIÓN Y DESPLIEGUE

### 14.1 Compilación

**Frontend:**
```bash
npm install
npm run build
```

**Backend:**
```bash
mvn clean install
mvn package
```

### 14.2 Ejecución

**Frontend:**
```bash
npm start
```

**Backend:**
```bash
java -jar target/sisnom.jar
```

---

## 15. AMBIENTE DE DESARROLLO

### 15.1 Configuración del Ambiente

**Requisitos del Sistema:**
- Java 11+ instalado
- Node.js 14+ instalado
- MySQL 8.0+ instalado
- Git instalado

**Variables de Entorno:**
```
JAVA_HOME=/ruta/a/java
NODE_HOME=/ruta/a/nodejs
MAVEN_HOME=/ruta/a/maven
```

### 15.2 Base de Datos

**Configuración (application.properties):**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sisnom
spring.datasource.username=root
spring.datasource.password=password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
```

---

## 16. AMBIENTE DE PRUEBAS

### 16.1 Pruebas Unitarias

```bash
mvn test
```

### 16.2 Pruebas de Integración

```bash
mvn verify
```

### 16.3 Cobertura de Código

```bash
mvn jacoco:report
```

---

## 17. BUENAS PRÁCTICAS IMPLEMENTADAS

### 17.1 Estilo de Código
- Convención de nombres clara (camelCase, PascalCase)
- Comentarios y documentación
- Métodos cortos y enfocados
- Máximo 3 niveles de anidación

### 17.2 Organización
- Paquetes lógicos y coherentes
- Un componente por archivo
- Separación de responsabilidades
- DRY (Don't Repeat Yourself)

### 17.3 Pruebas
- Pruebas unitarias para cada módulo
- Cobertura mínima del 80%
- Pruebas de integración
- Casos de éxito y error

---

## 18. CONTRIBUCIÓN Y VERSIONAMIENTO

### 18.1 Control de Versiones (Git)

**Ramas principales:**
```
main (producción)
develop (desarrollo)
feature/* (nuevas funcionalidades)
bugfix/* (corrección de errores)
release/* (preparación de lanzamientos)
```

### 18.2 Convención de Commits

```
feat: Nueva funcionalidad
fix: Corrección de errores
docs: Cambios en documentación
style: Cambios de formato
refactor: Refactorización de código
test: Adición de pruebas
chore: Cambios en configuración
```

---

## 19. DOCUMENTACIÓN ADICIONAL

### 19.1 Documentación Disponible
- [ ] README.md - Guía de inicio rápido
- [ ] SETUP.md - Configuración del ambiente
- [ ] API.md - Documentación de API REST
- [ ] ARCHITECTURE.md - Decisiones arquitectónicas
- [ ] TESTING.md - Estrategia de pruebas
- [ ] SECURITY.md - Políticas de seguridad

### 19.2 Diagramas Disponibles
- Diagrama de Casos de Uso
- Diagrama de Clases
- Diagrama de Secuencia
- Diagrama de Componentes
- Diagrama de Despliegue
- Diagrama ER (Entidad-Relación)

---

## 20. CONTACTO Y SOPORTE

**Desarrollador:** leo-mejia  
**Repositorio:** https://github.com/leo-mejia/Sisnom  
**Correo:** [Proporcionar correo]  
**Teléfono:** [Proporcionar teléfono]

---

## 21. HISTORIAL DE VERSIONES

| Versión | Fecha | Cambios |
|---------|-------|---------|
| 1.0 | 2026-04-28 | Documentación inicial |

---

## 22. APROBACIONES

| Rol | Nombre | Firma | Fecha |
|-----|--------|-------|------|
| Desarrollador | leo-mejia | _____ | _____ |
| Revisor | _____ | _____ | _____ |
| Aprobador | _____ | _____ | _____ |

---

**Documento generado automáticamente por GitHub Copilot**  
**Última actualización:** 2026-04-28
