# 🚀 CÓMO EJECUTAR EL PROYECTO

## Opción 1: Ejecución Directa (Recomendado)

### Windows PowerShell
```powershell
# Navegar al directorio del proyecto
cd C:\TrabajoFinalProgramacion2\ProyectoFinalP2

# Ejecutar la aplicación
.\mvnw.cmd javafx:run
```

### Linux/Mac
```bash
# Navegar al directorio del proyecto
cd /path/to/ProyectoFinalP2

# Ejecutar la aplicación
./mvnw javafx:run
```

## Opción 2: Compilar y Ejecutar

### Paso 1: Compilar
```bash
.\mvnw.cmd clean compile
```

### Paso 2: Ejecutar
```bash
.\mvnw.cmd javafx:run
```

## Opción 3: Usando IDE (IntelliJ IDEA / Eclipse / VS Code)

### IntelliJ IDEA
1. Abrir el proyecto
2. Esperar a que Maven descargue las dependencias
3. Clic derecho en `App.java` → Run 'App.main()'

### Eclipse / VS Code
1. Importar como proyecto Maven
2. Esperar a la descarga de dependencias
3. Buscar la clase `App.java`
4. Ejecutar

## 📋 Credenciales de Prueba

### Como Administrador
- **Correo:** admin@plataforma.com
- **Contraseña:** admin123

### Como Usuario Regular
- **Correo:** juan@email.com
- **Contraseña:** juan123

O también puedes registrarte como nuevo usuario.

## 🎯 Funcionalidades Disponibles

### Usuario
- ✅ Cotizar tarifas de envío
- ✅ Crear nuevos envíos
- ✅ Ver mis envíos
- ✅ Consultar historial
- ✅ Gestionar perfil
- ✅ Agregar direcciones frecuentes
- ✅ Administrar métodos de pago

### Administrador
- ✅ Gestión completa de usuarios
- ✅ Gestión de repartidores
- ✅ Asignación de envíos a repartidores
- ✅ Cambio de estados de envíos
- ✅ Ver métricas en tiempo real
- ✅ Generar reportes CSV/PDF

## ⚠️ Solución de Problemas

### Error: JAVA_HOME not found
**Solución:** Configurar la variable de entorno JAVA_HOME
```powershell
# Windows PowerShell
$env:JAVA_HOME="C:\Program Files\Java\jdk-23"

# O agregar permanentemente en Variables de Entorno del Sistema
```

### Error: Módulos no encontrados
**Solución:** Recompilar el proyecto
```bash
.\mvnw.cmd clean compile
```

### Error: Archivo FXML no encontrado
**Solución:** Verificar que el archivo esté en `src/main/resources`

### Dependencias no se descargan
**Solución:** Limpiar caché de Maven
```bash
.\mvnw.cmd clean install -U
```

## 📊 Datos de Prueba Pre-cargados

El sistema incluye automáticamente:
- **3 usuarios** (1 admin, 2 regulares)
- **3 repartidores** en diferentes estados
- **4 envíos** con distintos estados
- **Múltiples direcciones** asociadas
- **Métodos de pago** configurados

## 🎨 Flujo de Uso Recomendado

### Para Usuario
1. Iniciar sesión con credenciales de usuario
2. Ir a "Cotizar Tarifa" para ver cómo funciona
3. Crear un nuevo envío con "Nuevo Envío"
4. Ver tus envíos en "Mis Envíos"
5. Gestionar tu perfil y agregar direcciones

### Para Administrador
1. Iniciar sesión con credenciales de admin
2. Ir a "Gestión" → "Envíos" para ver todos los envíos
3. Asignar un repartidor a un envío solicitado
4. Cambiar el estado del envío
5. Ver métricas en tiempo real
6. Generar reportes CSV o PDF

## 🎓 Explicación de Patrones

El proyecto implementa 9 patrones de diseño:

**Singleton:** Una sola instancia de Empresa en toda la app
**Factory Method:** Creación de métodos de pago
**Builder:** Construcción de objetos Envio
**Facade:** Simplifica operaciones complejas
**Decorator:** Añade servicios adicionales a envíos
**Proxy:** Controla acceso a reportes
**Strategy:** Diferentes algoritmos de cálculo de tarifa
**Observer:** Notificaciones cuando cambia estado
**Command:** Encapsula acciones para undo/redo

## 📞 Soporte

Si tienes problemas:
1. Revisa este archivo
2. Consulta `INSTRUCCIONES_EJECUCION.md`
3. Verifica `README.md` para más detalles
4. Asegúrate de tener Java 23 instalado

---

**¡Disfruta la aplicación! 🎉**


