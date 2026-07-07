# Garden Twelve - Sistema Integrado de Gestion Logistica (SIGL)

<div align="center">
  <img src="logo.png" alt="Garden Twelve Logo" width="200" />
</div>

## 1. Identidad de la Empresa

Garden Twelve es una firma de desarrollo de software de alto rendimiento enfocada en la creacion de infraestructuras digitales escalables y robustas. Nuestro nombre fusiona la complejidad de la naturaleza estructurada ("Garden") con la rigidez de la logica y la ingenieria ("Twelve"). El objetivo es crear sistemas que crezcan fluidamente pero bajo el rigor absoluto de la tecnologia.

## 2. Descripcion del Proyecto

El Sistema Integrado de Gestion Logistica (SIGL) es una plataforma disenada para digitalizar y optimizar los procesos operativos de empresas de courier en Ecuador. El sistema abarca la trazabilidad de envios, gestion de despachos y generacion de reportes operacionales, eliminando la dependencia de procesos manuales y hojas de calculo.

El proyecto esta desarrollado en Java utilizando un patron de diseno MVC (Modelo-Vista-Controlador) con persistencia en archivos CSV. Cuenta con una interfaz grafica basada en Swing que ofrece tres perfiles de usuario: Administrador, Cliente y Repartidor, cada uno con un panel de navegacion independiente.

## 3. Problematica y Solucion

Las pequenas y medianas empresas de courier a menudo carecen de la digitalizacion necesaria para manejar el volumen logistico actual, operando con procesos manuales que limitan su capacidad de respuesta y trazabilidad. Los problemas principales incluyen:

- **Falta de trazabilidad en tiempo real:** Los clientes no pueden saber donde esta su paquete ni cuando llegara.
- **Gestion manual de despachos:** Los administradores usan hojas de calculo para asignar envios, lo que genera errores y demoras.
- **Sin verificacion de entrega:** No hay mecanismo para confirmar que el paquete fue recibido por la persona correcta.
- **Rutas no optimizadas:** Los repartidores no tienen acceso a rutas calculadas automaticamente, dependiendo del conocimiento personal de la ciudad.
- **Sin registro de intentos fallidos:** Cuando un envio no puede completarse, no queda registro del motivo para tomar acciones posteriores.

**Solucion Tecnica:**

Garden Twelve propone automatizar la cadena de valor logistica integrando las siguientes componentes:

- **Trazabilidad en tiempo real:** Los clientes pueden rastrear su envio en un mapa interactivo con animacion de la ruta, velocidad actual, distancia restante y tiempo estimado de llegada, todo actualizado cada 80 milisegundos.
- **Despacho automatizado:** Los envios se gestionan en una cola FIFO que garantiza el orden de atencion. Los administradores pueden visualizar y gestionar el estado de cada envio desde un panel centralizado.
- **Verificacion OTP de entrega:** Cuando el repartidor marca un envio como entregado, el sistema genera un PIN de 4 digitos que el cliente debe proporcionar para confirmar la recepcion. Esto elimina disputas sobre entregas no recibidas.
- **Optimizacion de rutas con Dijkstra:** El sistema modela la red vial de Quito como un grafo ponderado donde las parroquias son nodos y los tiempos de viaje son pesos de aristas. El algoritmo de Dijkstra calcula automaticamente la ruta mas corta desde el almacen central (Inaquito) hacia cualquier parroquia destino.
- **Registro de intentos fallidos:** Los repartidores pueden registrar el motivo de cada fallo de entrega con notas adicionales. Los intentos se almacenan en una pila LIFO para que los administradores consulten el fallo mas reciente primero.

## 4. Estructura de Datos

El sistema implementa las siguientes estructuras de datos fundamentales:

| Estructura | Descripcion | Uso en el Sistema |
|---|---|---|
| **Cola (Queue)** | Estructura FIFO donde el primero en entrar es el primero en salir | Los envios registrados aguardan asignacion a un repartidor y se despachan en orden de ingreso |
| **Pila (Stack)** | Estructura LIFO donde el ultimo en entrar es el primero en salir | Los intentos de entrega fallidos se almacenan permitiendo consultar el mas reciente como punto de partida |
| **Mapa (HashMap)** | Coleccion de pares clave-valor con acceso O(1) | Paquetes indexados por codigo de guia para busqueda instantanea |
| **Listas enlazadas** | Secuencias de elementos con insercion eficiente | Gestion de clientes, repartidores, usuarios, vehiculos y notificaciones |
| **Grafo ponderado** | Red de nodos conectados por aristas con pesos | Red vial de Quito con parroquias como nodos y minutos de viaje como pesos |

## 5. Arquitectura del Sistema

```
src/com/gardentwelve/
├── app/                          → Main.java, AppModel.java
├── controller/                   → Logica de negocio y algoritmos
│   ├── Dijkstra.java             → Ruta mas corta desde Inaquito
│   ├── TrackingSimulator.java    → Simulacion de tracking con Dijkstra
│   ├── RepartidorTrackingSimulator.java → Tracking del repartidor
│   ├── TrackingTarget.java       → Interfaz para callbacks de telemetria
│   ├── ClienteController.java    → Operaciones CRUD de clientes
│   ├── EnvioController.java      → Operaciones de envios
│   ├── PaqueteController.java    → Operaciones de paquetes
│   └── RepartidorController.java → Operaciones de repartidores
├── model/                        → Entidades del dominio
│   ├── Cliente.java, Envio.java, Paquete.java, Repartidor.java
│   ├── IntentoFallido.java, Usuario.java, Vehiculo.java, Notificacion.java
│   ├── Rol.java, EstadoEnvio.java, EstadoRepartidor.java, EstadoVehiculo.java
│   ├── estructuras/              → Estructuras de datos personalizadas
│   │   ├── Cola.java, Pila.java, Mapa.java
│   │   ├── ListaClientes.java, ListaRepartidores.java, ListaUsuarios.java
│   │   ├── ListaVehiculos.java, ListaNotificaciones.java
│   │   ├── GrafoParroquias.java, NodoParroquia.java, Arista.java
│   ├── persistencia/
│   │   └── CSVManager.java       → Carga y guardado de archivos CSV
│   └── util/
│       ├── DateUtils.java        → Formateo y parseo de fechas
│       └── Validator.java        → Validaciones de datos
└── view/                         → Interfaz grafica (Swing)
    ├── gui/
    │   ├── LoginPanel.java       → Pantalla de inicio de sesion
    │   ├── SidebarPanel.java     → Navegacion lateral con logo
    │   ├── DashboardPanel.java   → Resumen operativo del admin
    │   ├── MapPanel.java         → Mapa interactivo con layout force-directed
    │   ├── TrackingDijkstraPanel.java → Panel de ruta con animacion Dijkstra
    │   ├── TelemetryPanel.java   → Velocidad, trafico, distancia, ETA
    │   ├── TimelinePanel.java    → Linea de tiempo del envio
    │   ├── ErrorPanel.java       → Error de conexion
    │   ├── EnvioPanel.java       → Gestion CRUD de envios (admin)
    │   ├── PaquetePanel.java     → Gestion CRUD de paquetes
    │   ├── ClientePanel.java     → Gestion CRUD de clientes
    │   ├── RepartidorPanel.java  → Gestion CRUD de repartidores
    │   ├── IntentoPanel.java     → Registro de intentos fallidos (admin)
    │   ├── HistoryPanel.java     → Historial de operaciones
    │   ├── ConfigPanel.java      → Configuracion del sistema
    │   ├── components/           → Componentes reutilizables
    │   │   ├── GardenButton.java, GardenCard.java
    │   │   ├── EntityTable.java, EntityFormDialog.java
    │   │   ├── ConfirmationDialog.java, ToastNotification.java
    │   └── theme/
    │       └── GardenTheme.java  → Paleta de colores y fuentes
    ├── gui/admin/
    │   ├── AdminMainFrame.java   → Ventana principal del admin
    │   ├── AdminMapPanel.java    → Rastreo selectivo de paquetes
    │   ├── UsuarioPanel.java     → Gestion de usuarios
    │   ├── VerificacionLegalPanel.java → Estado legal de repartidores
    │   ├── FlotaPanel.java       → Gestion de vehiculos
    │   └── RutaPanel.java        → Visualizacion de rutas DMQ
    ├── gui/cliente/
    │   ├── ClienteMainFrame.java → Ventana principal del cliente
    │   ├── ClienteTrackingPanel.java → Rastreo en vivo con mapa
    │   └── ClientePedidoPanel.java   → Creacion de pedidos
    └── gui/repartidor/
        ├── RepartidorMainFrame.java  → Ventana principal del repartidor
        ├── RepartidorEntregasPanel.java → Entregas con verificacion OTP
        ├── RepartidorRutaPanel.java  → Ruta del dia con telemetria
        ├── RepartidorVerificacionPanel.java → Verificacion OTP independiente
        └── RepartidorIntentosPanel.java → Registro de fallos
```

## 6. Grafo Vial de Quito

El sistema modela la red vial de Quito como un grafo ponderado donde:

- **Nodos:** Parroquias de Quito
- **Aristas:** Conexiones viales entre parroquias
- **Pesos:** Minutos estimados de viaje entre parroquias

| Parroquia | Tipo |
|---|---|
| Inaquito | Origen (Almacen Central) |
| Jipijapa | Destino |
| San Juan | Destino |
| Solanda | Destino |
| Cumbaya | Destino |
| Calderon | Destino |
| Conocoto | Destino |
| El Condado | Destino |
| La Mariscal | Destino |

El algoritmo de Dijkstra calcula la ruta mas corta desde Inaquito hacia cualquier parroquia destino. La distancia en kilometros se deriva de los minutos de viaje asumiendo una velocidad promedio de 30 km/h.

## 7. Funcionalidades por Rol

### Cliente

- **Crear Pedido:** Seleccionar parroquia destino desde un ComboBox con todas las parroquias del grafo, ingresar punto de referencia, descripcion del paquete, peso y nivel de urgencia (Alta/Media/Baja). El sistema calcula automaticamente la distancia y el tiempo estimado de entrega mediante Dijkstra y muestra el resultado inmediatamente.
- **Rastreo en Vivo:** Panel con mapa interactivo que muestra la ruta animada desde Inaquito hasta el destino. Incluye telemetria dinamica con velocidad actual, estado del trafico, distancia restante en kilometros y tiempo estimado de llegada, todo actualizado cada 80 milisegundos.
- **Timeline de Estado:** Visualizacion del progreso del envio en una linea de tiempo: Registrado → En Despacho → En Ruta → En Destino → Entregado.
- **Auto-actualizacion:** El panel de rastreo se actualiza automaticamente cada 2 segundos para detectar cambios en el estado del envio.

### Repartidor

- **Mis Entregas:** Tabla con los envios asignados al repartidor, mostrando codigo de guia, destino, peso, estado y fecha. Los botones de accion se deshabilitan automaticamente cuando el envio ya esta entregado o fallido.
- **Marcar Entregado con Verificacion OTP:** Al hacer clic en "Marcar Entregado", se abre un dialogo tematico que genera un PIN de 4 digitos. El repartidor debe ingresar el PIN proporcionado por el cliente para confirmar la recepcion. Si el PIN es correcto, el envio se marca como ENTREGADO con fecha y hora actual.
- **Registrar Intento Fallido:** Al hacer clic en "Marcar Fallido", se abre un dialogo tematico (con colores del GardenTheme) donde el repartidor ingresa el motivo del fallo y notas adicionales opcionales. El intento se almacena en una pila LIFO.
- **Mi Ruta:** Panel con mapa que muestra la ruta calculada por Dijkstra hacia el destino mas cercano, con telemetria en vivo de velocidad, distancia restante y tiempo estimado. Se actualiza automaticamente cada 2 segundos.
- **Verificacion OTP Independiente:** Panel alternativo donde el repartidor puede generar un OTP para un envio y verificar el PIN del cliente de forma independiente.

### Administrador

- **Dashboard:** Resumen operativo con metricas clave del sistema.
- **Gestion CRUD:** Paneles separados para gestionar Clientes, Repartidores, Envios, Intentos Fallidos, Usuarios y Vehiculos. Cada panel incluye tabla con busqueda, botones de agregar/eliminar y dialogos de formulario tematicos.
- **Rastreo Selectivo:** Selector de envio con mapa Dijkstra, telemetria animada (velocidad, distancia, ETA) y panel de informacion detallada del envio seleccionado (guia, cliente, destino, peso, estado, unidad).
- **Rutas DMQ:** Visualizacion de rutas de entregas con telemetria en vivo y mapa interactivo.
- **Verificacion Legal:** Control del estado legal de los repartidores.
- **Flota Vehicular:** Gestion de vehiculos con placa, tipo, modelo, kilometraje y estado de mantenimiento.

## 8. Base de Datos (CSV)

El sistema persiste todos los datos en archivos CSV dentro del directorio `data/`, delimitados por punto y coma (`;`). La carga y guardado es automatica al iniciar y cerrar la aplicacion.

| Archivo | Contenido |
|---|---|
| `clientes.csv` | Cedula, nombre, apellido, email, telefono, fecha de registro |
| `repartidores.csv` | Cedula, nombre, apellido, licencia, estado, ultima actualizacion, placa del vehiculo |
| `envios.csv` | Codigo de guia, cedula del cliente, destino, peso, estado, fecha de creacion, fecha de entrega, parroquia destino, referencia destino |
| `paquetes.csv` | Codigo de guia, descripcion, peso, tipo de manejo, fecha de registro, urgencia |
| `intentos_fallidos.csv` | Codigo de guia, motivo, fecha, notas |
| `usuarios.csv` | Username, password, rol, cedula asociada |
| `vehiculos.csv` | Placa, tipo, modelo, kilometraje, fecha de mantenimiento, estado |
| `notificaciones.csv` | Codigo de guia, cedula del cliente, mensaje, fecha, leido |

## 9. Tema Visual

El sistema usa un tema oscuro consistente definido en `GardenTheme.java`:

| Constante | Valor | Uso |
|---|---|---|
| `COLOR_FONDO_PRINCIPAL` | `#1E222B` | Fondo general de la aplicacion |
| `COLOR_FONDO_TARJETAS` | `#252930` | Fondo de paneles y tarjetas |
| `COLOR_VERDE_PRIMARIO` | `#00D26A` | Botones principales, acentos, mensajes de exito |
| `COLOR_VERDE_OSCURO` | `#0A2B1C` | Encabezados de tablas |
| `COLOR_ACENTO` | `#61AFEF` | Acento azul para campos de texto |
| `COLOR_ROJO_ERROR` | `#FF4D4D` | Errores, eliminacion, botones destructivos |
| `COLOR_ALERTA` | `#FFA500` | Advertencias |
| `COLOR_TEXTO_PRINCIPAL` | `#FFFFFF` | Texto principal (blanco) |
| `COLOR_TEXTO_SECUNDARIO` | `#8A94A6` | Texto secundario (gris) |
| `COLOR_RUTA_INACTIVA` | `#2A3441` | Bordes y lineas |
| `FONT_TITLE` | SansSerif 24 Bold | Titulos principales |
| `FONT_LARGE_NUMBER` | SansSerif 36 Bold | Valores grandes de telemetria |
| `FONT_BOLD` | SansSerif 12 Bold | Subtitulos y etiquetas |
| `FONT_REGULAR` | SansSerif 12 Plain | Texto normal |
| `FONT_SUBTITLE` | SansSerif 14 Plain | Subtitulos |

## 10. Compilacion y Ejecucion

### Requisitos
- Java JDK 17 o superior
- Windows (PowerShell)

### Compilar
```powershell
$files = Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName }
javac -d bin -encoding UTF-8 $files
```

### Ejecutar
```powershell
java -cp bin com.gardentwelve.app.Main
```

### Credenciales de Acceso

| Usuario | Password | Rol | Cedula |
|---|---|---|---|
| admin | admin123 | ADMIN | |
| cliente | cliente123 | CLIENTE | 1712345678 |
| repartidor | rep123 | REPARTIDOR | 1798765432 |

## 11. Roles y Permisos

| Accion | Admin | Cliente | Repartidor |
|---|---|---|---|
| Ver Dashboard | Si | No | No |
| CRUD Clientes | Si | No | No |
| CRUD Repartidores | Si | No | No |
| CRUD Envios | Si | No | No |
| CRUD Paquetes | Si | No | No |
| Crear Pedido | No | Si | No |
| Rastrear Envio | Si | Si | No |
| Marcar Entregado (OTP) | No | No | Si |
| Registrar Intento Fallido | Si | No | Si |
| Ver Ruta Asignada | No | No | Si |
| Verificar Legal | Si | No | No |
| Gestionar Flota | Si | No | No |
| Gestionar Usuarios | Si | No | No |

## 12. Diagrama de Clases Principal

```
┌─────────────┐     ┌──────────────┐     ┌─────────────────┐
│   AppModel  │────→│  CSVManager  │────→│  Archivos CSV   │
│             │     │  (estatica)  │     │    data/*.csv    │
├─────────────┤     └──────────────┘     └─────────────────┘
│ getCola()        → Cola<Envio>
│ getPila()        → Pila<IntentoFallido>
│ getMapa()        → Mapa<String, Paquete>
│ getListaClientes() → ListaClientes
│ getListaRepartidores() → ListaRepartidores
│ getGrafoParroquias() → GrafoParroquias
└─────────────┘

┌─────────────────┐     ┌──────────────────┐
│     Dijkstra     │────→│ GrafoParroquias  │
│                  │     │                  │
│ calcularDesdeInaquito()│ nodos: NodoParroquia[]
│ calcularRutaMasCorta() │ aristas: Arista[]
└─────────────────┘     └──────────────────┘

┌──────────────────┐     ┌─────────────────┐
│ TrackingSimulator │────→│ TrackingTarget   │
│                  │     │  (interfaz)      │
│ startSimulation()│     │  updateProgress()│
│ simulateEnvio()  │     │  updateTelemetry()│
└──────────────────┘     │  updateState()   │
                         └─────────────────┘
```
