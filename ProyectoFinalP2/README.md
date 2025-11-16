# Plataforma Logística - Proyecto Final Programación 2

## Descripción del Proyecto

Aplicación completa en JavaFX llamada **PlataformaLogistica**, desarrollada con Java Oracle versión 23.0.2. Sistema de logística y envíos urbanos tipo "same-day" que permite a usuarios finales solicitar recolecciones y entregas dentro de la ciudad.

## Características Principales

### Funcionalidades para Usuarios
- **RF-001**: Registrarse y/o iniciar sesión
- **RF-002**: Gestionar perfil (nombre, correo, teléfono, direcciones frecuentes)
- **RF-003**: Cotizar tarifa de envío según origen, destino, peso, volumen y prioridad
- **RF-004**: Crear, modificar y cancelar solicitudes de envío antes de ser asignadas
- **RF-005**: Pagar envíos y consultar comprobantes
- **RF-006**: Rastrear estado del envío (Solicitado, Asignado, En Ruta, Entregado, Incidencia)
- **RF-007**: Agregar servicios adicionales al envío (seguro, frágil, firma, prioridad)
- **RF-008**: Consultar historial de envíos con filtros por fecha y estado
- **RF-009**: Descargar reportes en formato CSV o PDF

### Funcionalidades para Administradores
- **RF-010**: Gestionar usuarios (crear, actualizar, eliminar, listar)
- **RF-011**: Gestionar repartidores y su disponibilidad
- **RF-012**: Asignar/reasignar envíos, registrar incidencias y cambios de estado
- **RF-013**: Panel de métricas (tiempos promedio, ingresos por periodo, incidencias por zona)
- **RF-014**: Visualización de métricas con gráficos JavaFX Charts

## Estructura del Proyecto

```
ProyectoFinalP2/
├── src/
│   └── main/
│       ├── java/
│       │   └── co/edu/uniquindio/proyectofinalp2/
│       │       ├── App.java                          # Clase principal de la aplicación
│       │       ├── model/                            # Entidades principales
│       │       │   ├── Usuario.java
│       │       │   ├── Repartidor.java
│       │       │   ├── Envio.java
│       │       │   ├── Direccion.java
│       │       │   ├── Tarifa.java
│       │       │   ├── Pago.java
│       │       │   ├── MetodoPago.java
│       │       │   ├── Empresa.java
│       │       │   └── Enums (EstadoEnvio, TipoUsuario, etc.)
│       │       ├── controller/                       # Lógica de negocio
│       │       │   ├── ServicioUsuarios.java
│       │       │   ├── ServicioEnvios.java
│       │       │   ├── ServicioCotizacion.java
│       │       │   ├── ServicioPagos.java
│       │       │   ├── ServicioRepartidores.java
│       │       │   └── GeneradorReportes.java
│       │       ├── viewController/                   # Controladores de vistas
│       │       │   ├── LoginViewController.java
│       │       │   ├── RegistroViewController.java
│       │       │   ├── UsuarioViewController.java
│       │       │   └── AdminViewController.java
│       │       ├── patterns/                         # Patrones de diseño
│       │       │   ├── singleton/                    # Patrón Singleton
│       │       │   ├── factory/                      # Patrón Factory Method
│       │       │   ├── builder/                      # Patrón Builder
│       │       │   ├── facade/                       # Patrón Facade
│       │       │   ├── decorator/                    # Patrón Decorator
│       │       │   ├── proxy/                        # Patrón Proxy
│       │       │   ├── strategy/                     # Patrón Strategy
│       │       │   ├── observer/                     # Patrón Observer
│       │       │   └── command/                      # Patrón Command
│       │       ├── dto/                              # Data Transfer Objects
│       │       │   ├── ReporteDTO.java
│       │       │   ├── CotizacionDTO.java
│       │       │   └── MetricaDTO.java
│       │       ├── util/                             # Utilidades
│       │       │   ├── InicializadorDatos.java
│       │       │   └── Sesion.java
│       │       └── exceptions/                       # Excepciones personalizadas
│       │           └── PlataformaLogisticaException.java
│       ├── resources/
│       │   └── co/edu/uniquindio/proyectofinalp2/
│       │       └── view/
│       │           ├── LoginView.fxml
│       │           ├── RegistroView.fxml
│       │           ├── UsuarioView.fxml
│       │           └── AdminView.fxml
│       └── module-info.java                          # Configuración de módulos
├── pom.xml                                           # Configuración Maven
└── README.md
```

## Tecnologías y Dependencias

- **Java**: Oracle JDK 23.0.2
- **JavaFX**: 17.0.6
- **Maven**: Gestión de dependencias
- **Apache POI**: 5.2.5 (generación de reportes Excel/CSV)
- **Apache PDFBox**: 2.0.29 (generación de reportes PDF)

## Patrones de Diseño Implementados

### Patrones Creacionales
1. **Singleton** (`PlataformaLogisticaSingleton`): Garantiza una única instancia de Empresa
2. **Factory Method** (`FactoryMetodoPago`): Centraliza la creación de objetos de pago
3. **Builder** (`EnvioBuilder`): Construcción flexible de objetos Envio

### Patrones Estructurales
4. **Facade** (`PlataformaFacade`): Simplifica operaciones complejas
5. **Decorator** (`ServicioAdicionalDecorator`): Añade servicios adicionales dinámicamente
6. **Proxy** (`ReporteProxy`): Controla acceso a reportes

### Patrones de Comportamiento
7. **Strategy** (`CalculoTarifaStrategy`): Permite diferentes algoritmos de cálculo
8. **Observer** (`SistemaObservableEnvio`): Notifica cambios de estado
9. **Command** (`Comando`): Encapsula acciones para undo/redo

## Principios SOLID

- **SRP**: Cada clase tiene una única responsabilidad
- **OCP**: Abierto para extensión, cerrado para modificación
- **LSP**: Las subclases pueden sustituir a sus clases base
- **ISP**: Interfaces específicas y cohesivas
- **DIP**: Dependencia de abstracciones, no de implementaciones

## Configuración e Instalación

### Requisitos Previos
- Java JDK 23.0.2
- Maven 3.6+
- IDE (IntelliJ IDEA, Eclipse o VS Code)

### Pasos de Instalación

1. Clonar el repositorio
2. Abrir el proyecto en el IDE
3. Esperar a que Maven descargue las dependencias
4. Compilar el proyecto:
   ```bash
   mvn clean compile
   ```
5. Ejecutar la aplicación:
   ```bash
   mvn javafx:run
   ```

## Usuarios de Prueba

### Administrador
- **Correo**: admin@plataforma.com
- **Contraseña**: admin123

### Usuario Regular
- **Correo**: juan@email.com
- **Contraseña**: juan123

## Datos de Prueba

La aplicación incluye datos de prueba pre-cargados:
- 3 usuarios (1 administrador, 2 usuarios regulares)
- 3 repartidores
- 4 envíos con diferentes estados
- Direcciones y métodos de pago asociados

## Funcionalidades por Implementar

Las siguientes vistas están estructuradas pero requieren implementación completa:
- Vista de cotización detallada
- Vista de historial con filtros avanzados
- Vista de métricas del administrador
- Generación de reportes CSV/PDF (estructura lista, requiere configuración de dependencias)

## Autores

Equipo de Desarrollo - Programación 2

## Licencia

Uso educativo únicamente

