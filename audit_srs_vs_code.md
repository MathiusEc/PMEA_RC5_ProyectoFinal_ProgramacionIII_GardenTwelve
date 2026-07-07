# Auditoría SRS vs Código — Garden Twelve (SIGL)

> **Fecha:** 2026-07-06  
> **Repositorio:** `PMEA_RC5_ProyectoFinal_ProgramacionIII_GardenTwelve`  
> **SRS:** `SRS - Garden Twelve-copia.pdf` (extraído via `pdfs.md`)

---

## Verificación de interfaz (GUI)

**Se detectó GUI (Java Swing) en este repositorio.**

Evidencia:
- El punto de entrada `Main.java` importa `javax.swing.*` y lanza `SwingUtilities.invokeLater(...)` para mostrar una ventana de login.
- Existen 18 paneles Swing en `view/gui/` más 5 subdirectorios (`admin/`, `cliente/`, `repartidor/`, `components/`, `theme/`) con frames y paneles dedicados por rol.
- Se utiliza un sistema de temas propio: `GardenTheme.java`.
- El sistema también soporta modo CLI vía flag `--cli`.

**Conclusión:** Todos los requisitos de interfaz son evaluables contra la GUI existente.

---

## Requisitos extraídos del SRS (con clasificación MoSCoW)

### Historias de Usuario y sus criterios de aceptación

| # | ID | Requisito | US | MoSCoW | Estado MoSCoW |
|---|----|-----------|----|--------|---------------|
| 1 | US1-CA1 | El usuario puede ver el estado actual del envío en tiempo real | US-1 | **Must Have** | Se evalúa |
| 2 | US1-CA2 | Se muestra un mapa interactivo con la ruta optimizada del vehículo | US-1 | **Must Have** | Se evalúa |
| 3 | US1-CA3 | Se muestra un mensaje de error si no hay conexión con el servidor de rastreo | US-1 | **Must Have** | Se evalúa |
| 4 | US2-CA1 | El sistema dispara una alerta push cuando el paquete cambia al estado "En destino" | US-2 | **Must Have** | Se evalúa |
| 5 | US2-CA2 | La notificación detalla el número de guía y el nombre del repartidor | US-2 | **Must Have** | Se evalúa |
| 6 | US2-CA3 | Se guarda la información de la hora de entrega en el historial | US-2 | **Must Have** | Se evalúa |
| 7 | US3-CA1 | El usuario puede ver su saldo de puntos acumulados en su perfil | US-3 | **Could Have** | DESCARTADO POR MoSCoW (Could Have) — no se evalúa ni se generan tareas |
| 8 | US3-CA2 | El sistema suma puntos automáticamente al confirmar una entrega exitosa | US-3 | **Could Have** | DESCARTADO POR MoSCoW (Could Have) — no se evalúa ni se generan tareas |
| 9 | US3-CA3 | Se muestra un catálogo de recompensas canjeables | US-3 | **Could Have** | DESCARTADO POR MoSCoW (Could Have) — no se evalúa ni se generan tareas |
| 10 | US4-CA1 | El administrador puede ingresar un número de cédula en el buscador | US-4 | **Should Have** | Se evalúa |
| 11 | US4-CA2 | El sistema cruza la información y muestra el estado de vigencia de licencias y antecedentes | US-4 | **Should Have** | Se evalúa |
| 12 | US4-CA3 | Se muestra un mensaje de alerta en rojo si existen bloqueos o suspensiones legales | US-4 | **Should Have** | Se evalúa |
| 13 | US5-CA1 | El gerente puede visualizar un dashboard con el listado de vehículos | US-5 | **Should Have** | Se evalúa |
| 14 | US5-CA2 | Se muestra el estado operativo (Activo, Inactivo, En Taller) | US-5 | **Should Have** | Se evalúa |
| 15 | US5-CA3 | Se guarda el registro de kilometraje y fecha del último mantenimiento | US-5 | **Should Have** | Se evalúa |
| 16 | US6-CA1 | Los nuevos envíos se insertan al final de la cola logística | US-6 | **Must Have** | Se evalúa |
| 17 | US6-CA2 | Los envíos se asignan al repartidor extrayendo siempre el primer elemento de la cola (FIFO) | US-6 | **Must Have** | Se evalúa |
| 18 | US6-CA3 | El sistema actualiza la cola en tiempo real sin pérdida de datos | US-6 | **Must Have** | Se evalúa |
| 19 | US7-CA1 | La app solicita un código PIN o firma digital al momento de la entrega | US-7 | **Should Have** | Se evalúa |
| 20 | US7-CA2 | El sistema valida que el código ingresado coincida con el enviado previamente al cliente | US-7 | **Should Have** | Se evalúa |
| 21 | US7-CA3 | Se guarda la confirmación de seguridad en la base de datos de trazabilidad | US-7 | **Should Have** | Se evalúa |
| 22 | US8-CA1 | Al registrar una entrega fallida, el evento se "apila" en el historial del paquete | US-8 | **Should Have** | Se evalúa |
| 23 | US8-CA2 | La consulta de historial retorna primero el incidente más reciente (LIFO) | US-8 | **Should Have** | Se evalúa |
| 24 | US8-CA3 | Se permite agregar notas descriptivas al fallo (ej. "Nadie en casa") | US-8 | **Should Have** | Se evalúa |
| 25 | US9-CA1 | El sistema calcula el tiempo estimado de la ruta asignada al repartidor | US-9 | **Should Have** | Se evalúa |
| 26 | US9-CA2 | Se bloquea la asignación de nuevos paquetes si la ruta supera la jornada laboral restante | US-9 | **Should Have** | Se evalúa |
| 27 | US9-CA3 | El gerente recibe una alerta si hay paquetes sin asignar por falta de personal | US-9 | **Should Have** | Se evalúa |
| 28 | US10-CA1 | El sistema permite agregar etiquetas o tags ("Frágil", "Prioridad", etc.) al registrar el paquete | US-10 | **Could Have** | DESCARTADO POR MoSCoW (Could Have) — no se evalúa ni se generan tareas |
| 29 | US10-CA2 | Se muestra un manual rápido contextual en forma de pop-up al interactuar con categorías específicas | US-10 | **Could Have** | DESCARTADO POR MoSCoW (Could Have) — no se evalúa ni se generan tareas |
| 30 | US10-CA3 | La etiqueta de impresión incluye visualmente los iconos de trato preferencial | US-10 | **Could Have** | DESCARTADO POR MoSCoW (Could Have) — no se evalúa ni se generan tareas |

### Requisitos de implementación técnica (del SRS)

| # | ID | Requisito | US | MoSCoW |
|---|----|-----------|----|--------|
| 31 | US6-IMPL | Implementación en Java puro usando interfaz `Queue` (ej. `LinkedList`) | US-6 | Must Have |
| 32 | US8-IMPL | Implementación backend en Java usando `Stack` o `Deque` | US-8 | Should Have |
| 33 | US1-IMPL | Interfaz accesible e intuitiva (Silver UX), backend para cálculo de rutas | US-1 | Must Have |
| 34 | US5-IMPL | Vistas utilizando módulos de escritorio nativos en Java Swing | US-5 | Should Have |

---

## Evaluación (solo Must Have / Should Have)

### US-1: Rastreo de Paquetes y Visualización de Rutas (Must Have)

| # | Requisito | Estado | Evidencia | Comentario |
|---|-----------|--------|-----------|------------|
| 1 | US1-CA1: Ver estado actual del envío en tiempo real | **CUMPLE** | `ClienteTrackingPanel.java` L147-178, `TimelinePanel.java`, `TelemetryPanel.java` | El panel del cliente muestra el estado del envío (REGISTRADO -> EN_DESPACHO -> EN_RUTA -> EN_DESTINO -> ENTREGADO) con actualización dinámica, timeline visual y telemetría (velocidad, tráfico). `TrackingSimulator` simula progreso en tiempo real. |
| 2 | US1-CA2: Mapa interactivo con ruta optimizada | **CUMPLE** | `TrackingDijkstraPanel.java`, `MapPanel.java`, `Dijkstra.java`, `GrafoParroquias.java` | Grafo de 27 parroquias del DMQ con aristas ponderadas en minutos. Dijkstra calcula la ruta más corta desde Iñaquito. `MapPanel` renderiza el grafo con nodos, aristas y ruta resaltada. Es un mapa basado en grafo propio (no API cartográfica externa), pero cumple con mostrar ruta optimizada interactiva. |
| 3 | US1-CA3: Mensaje de error si no hay conexión | **CUMPLE** | `ErrorPanel.java`, `TrackingSimulator.java` L88-93, L115-123 | `ErrorPanel` muestra un mensaje "Error de Conexión" con icono de advertencia y botón "Reintentar Conexión". `TrackingSimulator` simula desconexión y `retryConnection()` reestablece. |
| 33 | US1-IMPL: Interfaz accesible, backend rutas | **CUMPLE** | Toda la carpeta `view/gui/`, `Dijkstra.java`, `GrafoParroquias.java` | GUI Swing con tema personalizado, paneles por rol, cálculo de rutas con Dijkstra sobre grafo de parroquias. |

### US-2: Notificación de Llegada de Envío (Must Have)

| # | Requisito | Estado | Evidencia | Comentario |
|---|-----------|--------|-----------|------------|
| 4 | US2-CA1: Alerta push cuando paquete cambia a "En destino" | **PARCIAL** | `ClienteNotificacionPanel.java` L64-70 | El panel filtra envíos con estado `EN_DESTINO` o `ENTREGADO` y genera cards de notificación. Sin embargo, **no es un push proactivo** — el usuario debe navegar al panel de notificaciones manualmente para ver las alertas. No existe un listener ni callback que dispare un pop-up automáticamente al cambiar el estado. |
| 5 | US2-CA2: Notificación detalla número de guía y nombre del repartidor | **PARCIAL** | `ClienteNotificacionPanel.java` L96-103 | La notificación muestra el `codigoGuia` y un mensaje descriptivo. **No se muestra el nombre del repartidor** en la card de notificación. Solo dice "El envio GT-XXXX ha llegado a tu zona." |
| 6 | US2-CA3: Se guarda hora de entrega en historial | **CUMPLE** | `Envio.java` L119-125 (`fechaEntrega`), `RepartidorVerificacionPanel.java` L168-170, `ClienteHistorialPanel.java` L89-101 | `Envio.fechaEntrega` se establece al confirmar entrega vía OTP o al marcar como entregado. `ClienteHistorialPanel` muestra todos los envíos del cliente con fecha. El CSV persiste los datos. |

### US-4: Verificación de Estado Legal del Repartidor (Should Have)

| # | Requisito | Estado | Evidencia | Comentario |
|---|-----------|--------|-----------|------------|
| 10 | US4-CA1: Ingresar cédula en buscador | **CUMPLE** | `VerificacionLegalPanel.java` L49-66 | Campo de texto `txtCedula` + botón "Verificar" que invoca `verificarCedula()`. |
| 11 | US4-CA2: Cruza información, muestra estado de vigencia de licencias | **PARCIAL** | `VerificacionLegalPanel.java` L96-122 | Busca repartidor por cédula y muestra si su `EstadoRepartidor` es ACTIVO ("VIGENTE / SIN NOVEDAD") o SUSPENDIDO/INACTIVO. **No consulta un servicio externo ni simula APIs gubernamentales (ANT).** La "verificación" es contra el estado interno del modelo. La simulación interna es aceptable dado el alcance académico, pero no hay cruce contra datos de licencias/antecedentes reales ni simulados separadamente. |
| 12 | US4-CA3: Alerta en rojo si hay bloqueos/suspensiones | **CUMPLE** | `VerificacionLegalPanel.java` L110-112 | Si el estado no es ACTIVO, se muestra `lblResultado` con `COLOR_ROJO_ERROR` indicando "REQUIERE ATENCIÓN". |

### US-5: Control de Estado de Flota Vehicular (Should Have)

| # | Requisito | Estado | Evidencia | Comentario |
|---|-----------|--------|-----------|------------|
| 13 | US5-CA1: Dashboard con listado de vehículos | **PARCIAL** | `FlotaPanel.java`, `DashboardPanel.java` | Se muestra una tabla con "Cedula", "Repartidor", "Licencia", "Estado", "Ultima Actualizacion". **Sin embargo, no existe un modelo `Vehiculo` separado.** Los "vehículos" están representados implícitamente por los repartidores y sus licencias. No hay entidad `Vehiculo` con placa, tipo, modelo, etc. El dashboard muestra datos del repartidor, no del vehículo. |
| 14 | US5-CA2: Estado operativo (Activo, Inactivo, En Taller) | **PARCIAL** | `EstadoRepartidor.java` | Los estados son `ACTIVO`, `SUSPENDIDO`, `INACTIVO`. El SRS especifica `Activo`, `Inactivo`, **`En Taller`**. Falta el estado "En Taller" y estos estados pertenecen al repartidor, no a un vehículo. |
| 15 | US5-CA3: Registro de kilometraje y fecha último mantenimiento | **NO ENCONTRADO** | — | No existe ningún campo de kilometraje ni fecha de mantenimiento en ningún modelo del repositorio. |
| 34 | US5-IMPL: Vistas en Java Swing | **CUMPLE** | `FlotaPanel.java`, `AdminMainFrame.java` | Toda la UI del módulo admin usa Java Swing. |

### US-6: Despacho Secuencial de Pedidos — Colas (Must Have)

| # | Requisito | Estado | Evidencia | Comentario |
|---|-----------|--------|-----------|------------|
| 16 | US6-CA1: Nuevos envíos se insertan al final de la cola | **CUMPLE** | `Cola.java` L25-27 (`cola.offer(envio)`), `EnvioPanel.java` L89 | `Queue.offer()` inserta al final. Interfaz GUI con botón "Encolar Envio". |
| 17 | US6-CA2: Se extrae siempre el primer elemento (FIFO) | **CUMPLE** | `Cola.java` L34-36 (`cola.poll()`), `EnvioPanel.java` L103-116 | `Queue.poll()` extrae el primer elemento. Botón "Despachar" en GUI. |
| 18 | US6-CA3: Cola se actualiza en tiempo real sin pérdida | **CUMPLE** | `Cola.java` (LinkedList), `CSVManager.java` | La tabla se actualiza tras cada operación (`actualizarTabla()`). Persistencia CSV preserva datos. |
| 31 | US6-IMPL: Java puro con interfaz `Queue` / `LinkedList` | **CUMPLE** | `Cola.java` L11 (`Queue<Envio>`), L15 (`new LinkedList<>()`) | Exactamente `Queue<Envio> cola = new LinkedList<>()` como especifica el SRS. |

### US-7: Verificación en Dos Pasos para Entregas (Should Have)

| # | Requisito | Estado | Evidencia | Comentario |
|---|-----------|--------|-----------|------------|
| 19 | US7-CA1: Solicita PIN o firma digital al momento de la entrega | **CUMPLE** | `RepartidorVerificacionPanel.java` L79-90 | `JPasswordField` para ingresar PIN. Botón "Generar Nuevo OTP" genera código de 4 dígitos. Botón "Verificar PIN" valida. |
| 20 | US7-CA2: Valida que el código coincida | **CUMPLE** | `RepartidorVerificacionPanel.java` L141-175 | Compara `pinIngresado` contra `otpGenerados.get(codigoGuia)`. Si coincide: "PIN correcto. Entrega verificada." Si no: "PIN incorrecto." |
| 21 | US7-CA3: Se guarda confirmación en base de datos de trazabilidad | **PARCIAL** | `RepartidorVerificacionPanel.java` L166-171 | Al verificar el PIN, se cambia el estado a `ENTREGADO` y se guarda `fechaEntrega`. Se invoca `model.guardarCSV()`. **Sin embargo, no se guarda un registro de "confirmación de seguridad"** — solo se cambia el estado del envío. No hay un log de auditoría de verificaciones OTP exitosas/fallidas. |

### US-8: Registro de Entregas Fallidas — Pilas (Should Have)

| # | Requisito | Estado | Evidencia | Comentario |
|---|-----------|--------|-----------|------------|
| 22 | US8-CA1: Al registrar fallo, el evento se "apila" | **CUMPLE** | `Pila.java` L24-26 (`pila.push(intento)`), `RepartidorIntentosPanel.java` L54-58, `RepartidorEntregasPanel.java` L81-85 | `Stack.push()` apila el intento fallido. Tanto desde el panel de intentos como al marcar un envío como fallido. |
| 23 | US8-CA2: Consulta retorna primero el más reciente (LIFO) | **CUMPLE** | `RepartidorIntentosPanel.java` L82-93 | `Collections.reverse(todos)` invierte la lista obtenida de la pila para mostrar el más reciente primero en la tabla. `verUltimo()` usa `pila.verTope()`. |
| 24 | US8-CA3: Se permite agregar notas al fallo | **CUMPLE** | `IntentoFallido.java` L12 (`notas`), `RepartidorIntentosPanel.java` L47-49 | Campo "Notas" en el formulario. Se persiste en `IntentoFallido.notas`. |
| 32 | US8-IMPL: Java usando `Stack` o `Deque` | **CUMPLE** | `Pila.java` L6 (`import java.util.Stack`), L10 (`Stack<IntentoFallido>`) | Usa `java.util.Stack` exactamente como especifica el SRS. |

### US-9: Prevención de Saturación Horaria (Should Have)

| # | Requisito | Estado | Evidencia | Comentario |
|---|-----------|--------|-----------|------------|
| 25 | US9-CA1: Calcula tiempo estimado de ruta | **PARCIAL** | `RepartidorSaturacionPanel.java` L111-112 | Calcula `horasRuta = 1.0 + (cantidadEntregas * 0.5)`. Es una **estimación estática simplificada** (30 min por entrega + 1h base), **no usa el algoritmo Dijkstra** que ya existe en el proyecto para calcular distancias reales entre parroquias. |
| 26 | US9-CA2: Bloquea asignación si supera jornada | **PARCIAL** | `RepartidorSaturacionPanel.java` L117-127 | Se **muestra** un indicador visual ("SATURADO - Se excede la jornada" en rojo si > 8h), pero **no existe lógica de bloqueo real**. No hay ningún guard/check en `EnvioPanel.encolarEnvio()` ni en la asignación a repartidores que impida agregar más paquetes a un repartidor saturado. Es solo informativo. |
| 27 | US9-CA3: Alerta al gerente si hay paquetes sin asignar por falta de personal | **NO ENCONTRADO** | — | No existe ningún mecanismo de alerta al gerente sobre paquetes sin asignar. No se detectaron listeners, callbacks ni paneles que notifiquen esta condición en `AdminMainFrame` ni en ningún otro componente. |

---

## Resumen de evaluación

| Estado | Cantidad |
|--------|----------|
| CUMPLE | 17 |
| PARCIAL | 7 |
| NO ENCONTRADO | 2 |
| DESCARTADO (Could Have) | 6 |
| **Total evaluados** | **26** |

---

## Riesgos críticos

1. **US2-CA1 (Notificación push):** Las notificaciones no son proactivas. El SRS indica "el sistema *dispara* una alerta push", pero el código requiere que el usuario navegue manualmente al panel. En un contexto real, esto rompe la promesa de notificación proactiva al cliente.

2. **US9-CA2 (Bloqueo de asignación):** El panel muestra el estado de saturación pero **no bloquea la asignación**. Esto significa que un repartidor puede recibir envíos ilimitados a pesar de estar saturado. En un contexto operativo, esto genera riesgo de incumplimiento laboral.

3. **US5-CA3 (Kilometraje/mantenimiento):** La ausencia total de datos de mantenimiento vehicular deja una brecha funcional completa en la gestión de flota.

---

## Tareas pendientes (independientes, solo Must Have / Should Have)

### Tarea 1 — Notificación push proactiva al cambiar estado a "En destino"

- **Descripción:** Implementar un mecanismo de listener/observer en el modelo `Envio` que detecte cuando `estado` cambia a `EN_DESTINO` y dispare automáticamente un `ToastNotification` o diálogo modal en la interfaz del cliente, sin que el usuario deba navegar al panel de notificaciones.
- **Archivo(s)/módulo(s):**
  - `src/com/gardentwelve/model/Envio.java` — agregar PropertyChangeSupport o callback en `setEstado()`
  - `src/com/gardentwelve/view/gui/cliente/ClienteMainFrame.java` — registrar listener
  - `src/com/gardentwelve/view/gui/cliente/ClienteNotificacionPanel.java` — actualizar tras disparo
- **Criterio de aceptación:** Al cambiar el estado de un envío a `EN_DESTINO` (desde cualquier panel), el cliente logueado recibe inmediatamente un pop-up o toast con el mensaje sin necesidad de navegar.
- **Impacto si NO se resuelve:** Comportamiento incompleto — el SRS dice "dispara" una alerta, pero actualmente requiere acción del usuario. No causa fallo técnico pero incumple el requisito funcional.
- **Impacto si SÍ se resuelve:** Bajo riesgo. Agregar un listener en `setEstado()` podría afectar cualquier código que modifique estados de envío, pero dado que `setEstado()` ya se usa de forma controlada, es seguro.
- **Etiqueta de riesgo:** MODERADO
- **Factibilidad:** REQUIERE COORDINACIÓN con Tarea 2 (ambas modifican `ClienteNotificacionPanel` y la forma en que se muestra la notificación)

---

### Tarea 2 — Incluir nombre del repartidor en la notificación

- **Descripción:** Modificar `ClienteNotificacionPanel.crearNotificacionCard()` para que el mensaje incluya el nombre del repartidor asignado al envío cuando el estado sea `EN_DESTINO`.
- **Archivo(s)/módulo(s):**
  - `src/com/gardentwelve/view/gui/cliente/ClienteNotificacionPanel.java` L96-103
- **Criterio de aceptación:** La notificación para estado `EN_DESTINO` dice: "El envío GT-XXXX ha llegado a tu zona. Repartidor: [Nombre Apellido]. Prepárate para recibirlo."
- **Impacto si NO se resuelve:** Incumplimiento parcial del criterio US2-CA2. No causa fallo funcional.
- **Impacto si SÍ se resuelve:** Riesgo nulo. Es un cambio de texto en la UI.
- **Etiqueta de riesgo:** BAJO
- **Factibilidad:** REQUIERE COORDINACIÓN con Tarea 1 (ambas tocan `ClienteNotificacionPanel.crearNotificacionCard()`)

---

### Tarea 3 — Crear modelo `Vehiculo` y asociarlo al módulo de flota

- **Descripción:** Crear una clase `Vehiculo` con campos: placa, tipo, modelo, estado operativo (`Activo`, `Inactivo`, `En Taller`), kilometraje, y fecha de último mantenimiento. Modificar `FlotaPanel` para que opere sobre vehículos asignados a repartidores, no directamente sobre repartidores. Esto cubre US5-CA1, US5-CA2 y US5-CA3 en un solo bloque.
- **Archivo(s)/módulo(s):**
  - [NUEVO] `src/com/gardentwelve/model/Vehiculo.java`
  - [NUEVO] `src/com/gardentwelve/model/EstadoVehiculo.java` (enum: ACTIVO, INACTIVO, EN_TALLER)
  - [NUEVO] `src/com/gardentwelve/model/estructuras/ListaVehiculos.java`
  - [MODIFICAR] `src/com/gardentwelve/model/Repartidor.java` — agregar campo `Vehiculo vehiculoAsignado`
  - [MODIFICAR] `src/com/gardentwelve/app/AppModel.java` — agregar `ListaVehiculos`
  - [MODIFICAR] `src/com/gardentwelve/view/gui/admin/FlotaPanel.java` — mostrar vehículos con km y fecha mantenimiento
  - [MODIFICAR] `src/com/gardentwelve/view/gui/DashboardPanel.java` — actualizar tabla de flota
  - [MODIFICAR] `src/com/gardentwelve/model/persistencia/CSVManager.java` — persistencia de vehículos
  - [NUEVO] `data/vehiculos.csv`
- **Criterio de aceptación:**
  1. Existe un modelo `Vehiculo` con placa, tipo, estadoVehiculo, kilometraje, fechaUltimoMantenimiento.
  2. `FlotaPanel` muestra columnas: Placa, Tipo, Estado (Activo/Inactivo/En Taller), Kilometraje, Último Mantenimiento.
  3. Se puede editar el estado y registrar kilometraje/mantenimiento.
  4. Los datos persisten en `vehiculos.csv`.
- **Impacto si NO se resuelve:** 3 criterios de US-5 quedan incompletos. No hay gestión real de flota vehicular.
- **Impacto si SÍ se resuelve:** Riesgo MODERADO. Modifica `AppModel` (punto central), `Repartidor` (modelo compartido), y `CSVManager` (persistencia compartida). El cambio en `Repartidor` afecta su serialización CSV y todos los paneles que muestran repartidores.
- **Etiqueta de riesgo:** MODERADO
- **Factibilidad:** SEGURA (no comparte cambios funcionales con otras tareas, aunque toca archivos compartidos como `AppModel` y `CSVManager`, las secciones que modifica son independientes)

---

### Tarea 4 — Integrar Dijkstra al cálculo de saturación horaria

- **Descripción:** Modificar `RepartidorSaturacionPanel` para que el cálculo de horas de ruta use el algoritmo `Dijkstra` existente (calculando distancia real en minutos para cada entrega según la parroquia de destino) en lugar de la estimación estática de 30 min/entrega.
- **Archivo(s)/módulo(s):**
  - [MODIFICAR] `src/com/gardentwelve/view/gui/repartidor/RepartidorSaturacionPanel.java` L105-127
  - Usa: `Dijkstra.java`, `GrafoParroquias.java`
- **Criterio de aceptación:** El panel muestra horas de ruta calculadas sumando los minutos reales de `Dijkstra.calcularDesdeInaquito(grafo, parroquiaDestino)` para cada envío asignado. Si la parroquia no está en el grafo, se usa un valor por defecto.
- **Impacto si NO se resuelve:** La estimación de carga horaria es imprecisa (30 min fijos vs. realidad de 3 a 30+ min según distancia), lo cual genera falsos positivos/negativos de saturación.
- **Impacto si SÍ se resuelve:** Bajo riesgo. Lee datos existentes (grafo, envíos) sin modificarlos. Solo cambia la lógica interna de cálculo del panel.
- **Etiqueta de riesgo:** BAJO
- **Factibilidad:** PRERREQUISITO DE Tarea 5 (si la estimación cambia, el bloqueo de asignación usará datos más precisos)

---

### Tarea 5 — Implementar bloqueo real de asignación por saturación

- **Descripción:** Agregar lógica que impida asignar nuevos paquetes a un repartidor cuya carga estimada supere la jornada laboral restante (8h). El check debe ejecutarse al momento de asignar un envío, no solo de forma visual.
- **Archivo(s)/módulo(s):**
  - [MODIFICAR] `src/com/gardentwelve/view/gui/EnvioPanel.java` — agregar validación al asignar repartidor
  - [MODIFICAR] `src/com/gardentwelve/view/gui/repartidor/RepartidorEntregasPanel.java` — validar en auto-asignación
  - Posiblemente un nuevo servicio o método utilitario de cálculo de carga
- **Criterio de aceptación:** Si se intenta asignar un envío a un repartidor cuya carga total supera 8h, el sistema muestra un `ToastNotification` de error y no asigna.
- **Impacto si NO se resuelve:** Riesgo laboral latente — repartidores pueden recibir cargas ilimitadas.
- **Impacto si SÍ se resuelve:** Riesgo moderado — podría bloquear envíos legítimos si el cálculo es demasiado conservador. La lógica de auto-asignación en `RepartidorEntregasPanel.obtenerEnviosAsignados()` y `RepartidorVerificacionPanel.obtenerEnviosAsignados()` auto-asigna envíos sueltos, y debe coordinarse.
- **Etiqueta de riesgo:** MODERADO
- **Factibilidad:** REQUIERE COORDINACIÓN con Tarea 4 (necesita cálculo preciso de horas) y con Tarea 6 (ambas tocan flujo de asignación de envíos)

---

### Tarea 6 — Alerta al gerente por paquetes sin asignar

- **Descripción:** Implementar una verificación periódica o por evento que detecte envíos en la cola sin repartidor asignado cuando todos los repartidores activos están saturados, y muestre una alerta visible en el panel del administrador.
- **Archivo(s)/módulo(s):**
  - [MODIFICAR] `src/com/gardentwelve/view/gui/admin/AdminMainFrame.java` — agregar indicador/alerta
  - [MODIFICAR] `src/com/gardentwelve/view/gui/DashboardPanel.java` — mostrar alerta en dashboard
  - Usa: lógica de saturación (Tarea 4/5)
- **Criterio de aceptación:** Si existen envíos en la cola sin repartidor y no hay repartidores disponibles (no saturados), se muestra un banner de alerta rojo en el Dashboard del admin con el conteo de paquetes pendientes.
- **Impacto si NO se resuelve:** El gerente no tiene visibilidad sobre la falta de capacidad operativa. No causa fallo técnico.
- **Impacto si SÍ se resuelve:** Bajo riesgo. Agrega un componente visual al dashboard sin modificar lógica de negocio.
- **Etiqueta de riesgo:** BAJO
- **Factibilidad:** PRERREQUISITO lógico: depende de que exista una lógica de cálculo de saturación (Tarea 4) para determinar "todos saturados". Puede implementarse parcialmente sin ella (ej. "hay N envíos sin repartidor").

---

### Tarea 7 — Registro de auditoría de verificaciones OTP

- **Descripción:** Crear un log que registre cada intento de verificación OTP (exitoso o fallido) con timestamp, código de guía, y resultado. Esto cumple US7-CA3 de forma completa ("guardar confirmación de seguridad en BD de trazabilidad").
- **Archivo(s)/módulo(s):**
  - [MODIFICAR] `src/com/gardentwelve/view/gui/repartidor/RepartidorVerificacionPanel.java` L141-175 — registrar resultado de verificación
  - [NUEVO] modelo o estructura para log de auditoría (podría ser archivo CSV o estructura en memoria)
  - [MODIFICAR] `src/com/gardentwelve/model/persistencia/CSVManager.java` — persistir log
- **Criterio de aceptación:** Tras cada intento de verificación OTP, se registra: timestamp, codigoGuia, resultado (EXITOSO/FALLIDO), y el registro persiste en `data/verificaciones_otp.csv`.
- **Impacto si NO se resuelve:** No hay trazabilidad de las verificaciones de seguridad. En un contexto real, esto dificulta auditorías de entregas disputadas.
- **Impacto si SÍ se resuelve:** Bajo riesgo. Agrega escritura a un nuevo CSV sin modificar flujos existentes.
- **Etiqueta de riesgo:** BAJO
- **Factibilidad:** SEGURA (solo agrega lógica nueva sin modificar lógica existente)

---

### Tarea 8 — Simulación de verificación legal externa (API ANT)

- **Descripción:** Enriquecer `VerificacionLegalPanel` para simular una consulta externa de datos legales. Actualmente solo verifica el estado interno (`EstadoRepartidor`). Se debería agregar un mock que simule respuesta de API de la ANT con datos como: vigencia de licencia, tipo de licencia, antecedentes de tránsito, para que la "verificación" sea más que el estado de RRHH interno.
- **Archivo(s)/módulo(s):**
  - [MODIFICAR] `src/com/gardentwelve/view/gui/admin/VerificacionLegalPanel.java` L96-122 — expandir la lógica de `verificarCedula()`
  - [MODIFICAR] `src/com/gardentwelve/model/Repartidor.java` — agregar campos: tipoLicencia, vigenciaLicencia, antecedentes
  - [MODIFICAR] `src/com/gardentwelve/model/persistencia/CSVManager.java` — actualizar serialización de repartidores
- **Criterio de aceptación:** Al verificar cédula, se muestra: estado legal (Activo/Suspendido/Inactivo), tipo de licencia, vigencia, y si tiene antecedentes. Los datos son pre-cargados en demo o CSV.
- **Impacto si NO se resuelve:** La verificación "legal" es superficial — solo muestra estado de RRHH, no datos de licencias/antecedentes. El SRS lo menciona como "consultas o simulación" — la simulación actual es mínima pero no vacía.
- **Impacto si SÍ se resuelve:** Riesgo moderado. Modifica `Repartidor.java` (modelo compartido) y `CSVManager` (persistencia). Todos los paneles que muestran datos de repartidor podrían verse afectados si cambia la serialización CSV.
- **Etiqueta de riesgo:** MODERADO
- **Factibilidad:** REQUIERE COORDINACIÓN con Tarea 3 (ambas modifican `Repartidor.java` agregando campos nuevos, y ambas tocan `CSVManager` para actualizar persistencia)

---

## Análisis de Factibilidad en Código Enredado

### Puntos de acoplamiento detectados

| Archivo compartido | Tareas que lo tocan | Naturaleza del conflicto |
|--------------------|---------------------|--------------------------|
| `AppModel.java` | T3 | Solo T3 agrega `ListaVehiculos`. Sin conflicto. |
| `Repartidor.java` | T3, T8 | **CONFLICTO:** T3 agrega `Vehiculo vehiculoAsignado` y T8 agrega campos legales (`tipoLicencia`, `vigenciaLicencia`). Ambas modifican la serialización CSV de `Repartidor`. Deben coordinarse para que los cambios al CSV sean compatibles. |
| `CSVManager.java` | T3, T7, T8 | **CONFLICTO:** T3 agrega carga/guardado de vehículos, T7 agrega log OTP, T8 modifica carga/guardado de repartidores. Las secciones de código son distintas pero los tres tocan el mismo archivo. Recomendación: ejecutar T3 -> T8 -> T7 para evitar merge conflicts. |
| `ClienteNotificacionPanel.java` | T1, T2 | **CONFLICTO:** T1 modifica el mecanismo de disparo de notificaciones y T2 modifica el contenido de la card. Deben ejecutarse juntas como un solo bloque. |
| `Envio.java` | T1 | Solo T1 toca `setEstado()`. Sin conflicto. |
| `EnvioPanel.java` | T5 | Solo T5. Sin conflicto. |
| `RepartidorSaturacionPanel.java` | T4 | Solo T4. Sin conflicto. |

### Bloques de entrega recomendados

| Bloque | Tareas | Motivo |
|--------|--------|--------|
| **Bloque A** | T1 + T2 | Ambas tocan `ClienteNotificacionPanel`. T1 cambia cómo se dispara la notificación, T2 cambia su contenido. Si se hacen por separado, T2 podría aplicarse sobre código que T1 va a reemplazar. |
| **Bloque B** | T3 + T8 | Ambas modifican `Repartidor.java` y `CSVManager.java`. Si se hacen por separado, la segunda encontrará el formato CSV ya cambiado por la primera y deberá adaptarse. Mejor hacerlas juntas. |
| **Bloque C** | T4 -> T5 | T5 (bloqueo real) depende del cálculo preciso de T4. Sin T4, el bloqueo usaría la estimación estática imprecisa. |

---

## Orden recomendado de ejecución

| Orden | Tarea | Motivo |
|-------|-------|--------|
| 1 | **T1 + T2 (Bloque A)** | Son cambios acotados a un solo panel (`ClienteNotificacionPanel`) + listener en `Envio`. Bajo riesgo de conflicto con el resto. Resuelven 2 Must Have parciales (US-2). |
| 2 | **T3 + T8 (Bloque B)** | Ambas amplían el modelo (`Repartidor`, nuevo `Vehiculo`). Hacerlas temprano estabiliza la capa de modelo y CSV antes de que otras tareas lean esos datos. Resuelven 3 Should Have (US-5) + mejoran US-4. |
| 3 | **T7** | Solo agrega un archivo CSV nuevo y lógica de logging en `RepartidorVerificacionPanel`. Depende de que `CSVManager` ya esté estable (post-Bloque B). Riesgo mínimo. |
| 4 | **T4** | Integra Dijkstra al panel de saturación. No modifica datos, solo lectura. Prerrequisito para T5. |
| 5 | **T5** | Implementa bloqueo real de asignación usando el cálculo mejorado de T4. |
| 6 | **T6** | Alerta al gerente. Se beneficia de la lógica de saturación (T4/T5) para determinar si "todos están saturados". Puede funcionar parcialmente sin ellas. |

> **Nota:** Los números de tarea no implican orden obligatorio salvo las dependencias explicitadas arriba. Las tareas de un mismo bloque deben ejecutarse juntas.
