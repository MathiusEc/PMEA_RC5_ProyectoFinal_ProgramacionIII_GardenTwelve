# Proyecto de Ingeniería de Requerimientos y Programación III — Garden Twelve

## 1. Identidad de la Empresa y Propuesta de Proyecto

### 1.1. Identidad corporativa
[cite_start]**Garden Twelve** es una firma de desarrollo de software de alto rendimiento enfocada en la creación de infraestructuras digitales escalables y robustas, combinando una estética industrial sólida con una visión moderna de ecosistemas tecnológicos interconectados[cite: 361].

### 1.2. Justificación del Nombre
[cite_start]El nombre nace con la idea de fusionar la complejidad de la naturaleza y la precisión matemática[cite: 363]:
* [cite_start]**"Garden"** simboliza el ecosistema de software como un entorno vivo que requiere diseño y cuidado[cite: 364].
* [cite_start]**"Twelve"** actúa como la estructura rígida de la ingeniería[cite: 364].

[cite_start]Ambos representan la filosofía de desarrollo orientada a crear sistemas que crecen con la fluidez de la naturaleza, pero bajo el rigor absoluto de la lógica binaria[cite: 365].

---

## 2. Definición del Problema (Sector Courier en Ecuador)

### 2.1. Contexto
[cite_start]Los servicios de courier se encargan del envío y retiro de todo tipo de paquetes y documentos de un punto geográfico a otro[cite: 371]. [cite_start]Actualmente, las empresas del sector operan bajo una perspectiva tradicional que prioriza el soporte tecnológico en el canal de ventas, dejando de lado la gestión integral del proceso logístico[cite: 372]. 

[cite_start]Las compañías emplean procesos manuales para llevar controles de la cadena de suministro, requiriendo un uso excesivo de recursos humanos para el manejo de los datos más relevantes[cite: 373]. [cite_start]Esta realidad se acentúa en las pequeñas y medianas empresas (PyMEs), las cuales dependen de herramientas como Excel rellenadas manualmente[cite: 374]. [cite_start]A esto se suma la brecha tecnológica en el Ecuador, donde la conversión de procesos analógicos a digitales representa un gran desafío organizativo y de familiarización con la tecnología[cite: 375].

### 2.2. Impacto Operativo
* [cite_start]**Limitaciones operativas:** Alta dependencia de recursos humanos para controlar datos debido al uso de metodologías tradicionales o Excel manual[cite: 379].
* [cite_start]**Insuficiencia frente al mercado:** El modelo actual es incapaz de responder de forma eficiente al incremento constante de la demanda global, forzando una digitalización acelerada[cite: 380].
* [cite_start]**Brecha tecnológica:** Reto significativo al transformar la cultura organizacional analógica en una cultura digital integral[cite: 381].

### 2.3. Propuesta de Solución: SIGL
[cite_start]Garden Twelve propone el desarrollo de un **Sistema Integrado de Gestión Logística (SIGL)**, una plataforma orientada a digitalizar y automatizar los procesos operativos de empresas de courier en el país[cite: 384]. El sistema contempla:
1. [cite_start]**Gestión de Despachos por Estructura de Cola (FIFO):** Los envíos registrados aguardan secuencialmente en una cola, garantizando justicia en el flujo de despacho en su estricto orden de ingreso[cite: 385, 539].
2. [cite_start]**Historial de Entregas Fallidas mediante Pilas (LIFO):** Los intentos fallidos se almacenan en una pila para que el operador consulte siempre el incidente más reciente como punto de partida inmediato para la reprogramación[cite: 386, 572, 581].

---

## 3. Glosario Técnico Operacional

* [cite_start]**Analítica Operacional:** Procesamiento de datos mediante el lenguaje Java para generar indicadores de rendimiento utilizando estructuras de datos avanzadas (colas y pilas), sustituyendo análisis manuales por reportes automatizados de precisión[cite: 390, 391].
* [cite_start]**Cliente:** Usuario final o empresa que requiere el envío de paquetes y demanda visibilidad total sobre el estado y recorrido de su entrega[cite: 392].
* [cite_start]**Lugar:** Puntos geográficos de origen y destino que integran la red logística y que son monitoreados por el sistema para asegurar la exactitud de los retiros y las entregas[cite: 393].
* [cite_start]**Necesidades:** Carencias de digitalización detectadas en las PyMEs centradas en eliminar la dependencia de procesos analógicos y reducir la brecha tecnológica[cite: 394, 395].
* [cite_start]**Requerimientos:** Especificaciones técnicas obligatorias que incluyen la trazabilidad en tiempo real, optimización de rutas y centralización de datos operativos[cite: 396].
* [cite_start]**SIGL:** Sistema Integrado de Gestión Logística; la plataforma central diseñada para transformar y automatizar la cadena de valor de las empresas de courier[cite: 397].
* [cite_start]**Trazabilidad:** Capacidad del sistema para registrar y seguir el flujo de un paquete de forma ininterrumpida a través de todas las etapas del proceso logístico[cite: 398].

---

## 4. Técnicas de Levantamiento de Requerimientos

### 4.1. Lluvia de Ideas (Brainstorming)
* [cite_start]**Clientes:** Enfocado en la interfaz gráfica amigable (UX/UI), protección de datos sensibles (Privacidad) y comunicación en tiempo real[cite: 403, 404, 405].
* [cite_start]**Gerentes:** Centrado en la edición y administración de rutas (Control logístico), control automático de vehículos (Gestión de flota) y el registro central de clientes[cite: 407, 408, 409].
* [cite_start]**Repartidores/Operaciones:** Sistema de geolocalización activo 24/7 e identificación especializada según el tipo de envío[cite: 411, 412].
* [cite_start]**Procesos Generales:** Verificación constante del estado del envío (Visibilidad) y gestión de prioridades (Urgencia)[cite: 414, 415].

### 4.2. Sesiones JAD (Joint Application Design)
[cite_start]Derivado de la retroalimentación de pares en el entorno del negocio[cite: 417]:
* [cite_start]**Clientes:** Capacidad de revisar estados desde la app, consultar rutas más rápidas, alertas automatizadas ("En destino") y sistema de recompensas por uso[cite: 419, 420, 421, 422].
* [cite_start]**Gerentes:** Validación legal del repartidor mediante cruce de cédula y verificación del mantenimiento de los activos vehiculares[cite: 424, 425].
* [cite_start]**Repartidores:** Controles de salud laboral para evitar la saturación de cargas horarias[cite: 427].
* [cite_start]**Procesos Generales:** Trato preferencial a paquetes especiales, protocolo de verificación en dos pasos (seguridad en la entrega) y guías estandarizadas de clasificación[cite: 429, 430, 431].

---

## 5. Especificación de Historias de Usuario

### 5.1. [cite_start]Evaluación bajo Metodología INVEST [cite: 159, 162, 163]

| US | Título | I | N | V | E | S | T |
| :--- | :--- | :---: | :---: | :---: | :---: | :---: | :---: |
| **US-1** | Rastreo de Paquetes y Visualización de Rutas | SÍ | SÍ | SÍ | SÍ | SÍ | SÍ |
| **US-2** | Notificación de Llegada de Envío | SÍ | SÍ | SÍ | SÍ | SÍ | SÍ |
| **US-3** | Sistema de Recompensas por Uso | SÍ | SÍ | SÍ | SÍ | SÍ | SÍ |
| **US-4** | Verificación de Estado Legal del Repartidor | SÍ | SÍ | SÍ | SÍ | SÍ | SÍ |
| **US-5** | Control de Estado de Flota Vehicular | SÍ | SÍ | SÍ | SÍ | SÍ | SÍ |
| **US-6** | Despacho Secuencial de Pedidos (Colas) | **NO** | **NO** | SÍ | SÍ | SÍ | SÍ |
| **US-7** | Verificación en Dos Pasos para Entregas | SÍ | SÍ | SÍ | SÍ | SÍ | SÍ |
| **US-8** | Registro de Entregas Fallidas (Pilas) | SÍ | SÍ | SÍ | SÍ | SÍ | SÍ |
| **US-9** | Prevención de Saturación Horaria | **NO** | SÍ | SÍ | SÍ | SÍ | SÍ |
| **US-10**| Guía de Paquete Preferencial | SÍ | SÍ | SÍ | SÍ | SÍ | SÍ |

### 5.2. [cite_start]Clasificación de Requerimientos y Priorización MoSCoW [cite: 165, 166]

| ID | Título de la Historia de Usuario | Clasificación Técnica | Prioridad MoSCoW |
| :--- | :--- | :--- | :--- |
| **US-1** | Rastreo de Paquetes y Visualización de Rutas | Requerimiento Funcional | **Must Have** |
| **US-2** | Notificación de Llegada de Envío | Requerimiento Funcional | **Must Have** |
| **US-3** | Sistema de Recompensas por Uso | Requerimiento Funcional | **Could Have** |
| **US-4** | Verificación de Estado Legal del Repartidor | Requerimiento Funcional | **Should Have** |
| **US-5** | Control de Estado de Flota Vehicular | Requerimiento Funcional | **Should Have** |
| **US-6** | Despacho Secuencial de Pedidos (Colas) | Requerimiento Funcional | **Must Have** |
| **US-7** | Verificación en Dos Pasos para Entregas | Requerimiento Funcional | **Should Have** |
| **US-8** | Registro de Entregas Fallidas (Pilas) | Requerimiento Funcional | **Should Have** |
| **US-9** | Prevención de Saturación Horaria | Requerimiento No Funcional | **Should Have** |
| **US-10**| Guía de Paquete Preferencial | Requerimiento No Funcional | **Could Have** |

---

### 5.3. Fichas Detalladas de Historias de Usuario

#### [cite_start]US-1: Rastreo de Paquetes y Visualización de Rutas [cite: 436, 442]
* [cite_start]**Como:** Cliente[cite: 441].
* [cite_start]**Quiero:** Revisar el estado de mi entrega y visualizar en la app las rutas más rápidas[cite: 443, 444].
* [cite_start]**Para:** Tener trazabilidad total sobre el recorrido geográfico de mi paquete[cite: 449, 450].
* **Criterios de Aceptación:**
  1. [cite_start]El usuario puede ver el estado actual del envío en tiempo real[cite: 445, 446].
  2. [cite_start]Se muestra un mapa interactivo con la ruta optimizada del vehículo[cite: 447].
  3. [cite_start]Se muestra un mensaje de error si no hay conexión con el servidor de rastreo[cite: 448].
* [cite_start]**Detalles de Implementación:** Interfaz accesible e intuitiva (Silver UX) para abarcar todas las edades[cite: 452]. [cite_start]Prototipado en Figma con backend centralizado en un bloque único para cálculo de rutas mediante consumo de APIs cartográficas[cite: 454, 455].

#### [cite_start]US-2: Notificación de Llegada de Envío [cite: 457]
* [cite_start]**Como:** Cliente[cite: 459].
* [cite_start]**Quiero:** Recibir una notificación vía app de la llegada del envío[cite: 460, 461].
* [cite_start]**Para:** Estar preparado para recibir el paquete sin generar tiempos de espera al repartidor[cite: 466, 467].
* **Criterios de Aceptación:**
  1. [cite_start]El sistema dispara una alerta push cuando el paquete cambia al estado "En destino"[cite: 462, 463].
  2. [cite_start]La notificación detalla el número de guía y el nombre del repartidor[cite: 464].
  3. [cite_start]Se guarda la información de la hora de entrega en el historial[cite: 465].
* [cite_start]**Detalles de Implementación:** Integración de un servicio de notificaciones en tiempo real, manteniendo modales de alerta simples con botones de acción grandes[cite: 470].

#### [cite_start]US-3: Sistema de Recompensas por Uso [cite: 472]
* [cite_start]**Como:** Cliente[cite: 474].
* [cite_start]**Quiero:** Acceder a un sistema de recompensas por uso de la app[cite: 475, 476].
* [cite_start]**Para:** Obtener beneficios, descuentos o envíos prioritarios en el futuro[cite: 477, 478, 479, 480, 481].
* **Criterios de Aceptación:**
  1. [cite_start]El usuario puede ver su saldo de puntos acumulados en su perfil[cite: 482, 483].
  2. [cite_start]El sistema suma puntos automáticamente al confirmar una entrega exitosa[cite: 484].
  3. [cite_start]Se muestra un catálogo de recompensas canjeables[cite: 485].
* [cite_start]**Detalles de Implementación:** Gamificación para incentivar la retención a largo plazo mediante el diseño de barras de progreso y medallas visuales en la interfaz[cite: 487, 488].

#### [cite_start]US-4: Verificación de Estado Legal del Repartidor [cite: 492, 493]
* [cite_start]**Como:** Gerente[cite: 494].
* [cite_start]**Quiero:** Ver el estado legal del repartidor ingresando su cédula[cite: 495, 496, 498].
* [cite_start]**Para:** Garantizar que el personal que opera la logística cumple con las normativas legales y de tránsito[cite: 502, 503].
* **Criterios de Aceptación:**
  1. [cite_start]El administrador puede ingresar un número de cédula en el buscador[cite: 497, 499].
  2. [cite_start]El sistema cruza la información y muestra el estado de vigencia de licencias y antecedentes[cite: 500].
  3. [cite_start]Se muestra un mensaje de alerta en rojo si existen bloqueos o suspensiones legales[cite: 501].
* [cite_start]**Detalles de Implementación:** Consultas o simulación mediante APIs de bases de datos gubernamentales (como la ANT) para mitigar riesgos operativos de tránsito[cite: 504, 506].

#### [cite_start]US-5: Control de Estado de Flota Vehicular [cite: 507, 510]
* [cite_start]**Como:** Gerente[cite: 512].
* [cite_start]**Quiero:** Verificar el estado de los vehículos que reparten los envíos[cite: 513, 514].
* [cite_start]**Para:** Poder centralizar los datos operativos y gestionar mantenimientos[cite: 515, 516, 517, 518].
* **Criterios de Aceptación:**
  1. [cite_start]El gerente puede visualizar un dashboard con el listado de vehículos[cite: 519, 520].
  2. [cite_start]Se muestra el estado operativo (Activo, Inactivo, En Taller)[cite: 521].
  3. [cite_start]Se guarda el registro de kilometraje y fecha del último mantenimiento[cite: 522].
* [cite_start]**Detalles de Implementación:** Desarrollo de vistas utilizando módulos de escritorio nativos en Java Swing, priorizando un despliegue rápido sin capas complejas[cite: 525].

#### [cite_start]US-6: Despacho Secuencial de Pedidos (Colas) [cite: 528, 529]
* [cite_start]**Como:** Sistema[cite: 531].
* [cite_start]**Quiero:** Gestionar el registro de envíos mediante una estructura de cola[cite: 532, 533].
* [cite_start]**Para:** Asegurar que los paquetes se despachen en el orden estricto de ingreso[cite: 538, 539].
* **Criterios de Aceptación:**
  1. [cite_start]Los nuevos envíos se insertan al final de la cola logística[cite: 534, 535].
  2. [cite_start]Los envíos se asignan al repartidor extrayendo siempre el primer elemento de la cola (FIFO)[cite: 536].
  3. [cite_start]El sistema actualiza la cola en tiempo real sin pérdida de datos[cite: 537].
* [cite_start]**Detalles de Implementación:** Programación en Java puro utilizando la interfaz integrada `Queue` (por ejemplo, mediante una instancia de `LinkedList`)[cite: 540, 542].

#### [cite_start]US-7: Verificación en Dos Pasos para Entregas [cite: 545, 546]
* [cite_start]**Como:** Repartidor[cite: 547, 548].
* [cite_start]**Quiero:** Ejecutar una verificación en dos pasos para la entrega del paquete[cite: 549, 550, 551, 552, 553].
* [cite_start]**Para:** Asegurar que el paquete es recibido por el destinatario correcto[cite: 558, 559].
* **Criterios de Aceptación:**
  1. [cite_start]La app solicita un código PIN o firma digital al momento de la entrega[cite: 554, 555].
  2. [cite_start]El sistema valida que el código ingresado coincida con el enviado previamente al cliente[cite: 556].
  3. [cite_start]Se guarda la confirmación de seguridad en la base de datos de trazabilidad[cite: 557].
* [cite_start]**Detalles de Implementación:** Generación de contraseñas de un solo uso (OTP - One-Time Password) en el backend y envío mediante notificación push o SMS[cite: 562].

#### [cite_start]US-8: Registro de Entregas Fallidas (Pilas) [cite: 565]
* [cite_start]**Como:** Repartidor[cite: 566, 567].
* [cite_start]**Quiero:** Que los intentos de entrega fallidos se almacenen y consulten mediante una pila[cite: 568, 569].
* [cite_start]**Para:** El operador o yo podamos consultar siempre el evento más reciente como punto de partida[cite: 574, 575, 576, 577, 578, 579].
* **Criterios de Aceptación:**
  1. [cite_start]Al registrar una entrega fallida, el evento se "apila" en el historial del paquete[cite: 570, 571].
  2. [cite_start]La consulta de historial retorna primero el incidente más reciente (LIFO)[cite: 572].
  3. [cite_start]Se permite agregar notas descriptivas al fallo (ej. "Nadie en casa")[cite: 573].
* [cite_start]**Detalles de Implementación:** Implementación técnica en el backend en Java utilizando clases de colecciones como `Stack` o `Deque`[cite: 582].

#### [cite_start]US-9: Prevención de Saturación Horaria [cite: 585]
* [cite_start]**Como:** Repartidor[cite: 586, 588].
* [cite_start]**Quiero:** Que el sistema evite la saturación de cargas horarias[cite: 587, 588].
* [cite_start]**Para:** Pueda cumplir con mi jornada laboral de forma segura y eficiente[cite: 589, 590, 591].
* **Criterios de Aceptación:**
  1. [cite_start]El sistema calcula el tiempo estimado de la ruta asignada al repartidor[cite: 592, 593].
  2. [cite_start]Se bloquea la asignación de nuevos paquetes si la ruta supera la jornada laboral restante[cite: 594].
  3. [cite_start]El gerente recibe una alerta si hay paquetes sin asignar por falta de personal[cite: 595].
* [cite_start]**Detalles de Implementación:** Algoritmos de cálculo de tiempos integrados con las distancias provistas por las APIs cartográficas de mapas[cite: 598].

#### [cite_start]US-10: Guía de Uso y Trato Preferencial [cite: 601]
* [cite_start]**Como:** Operador de Bodega[cite: 602, 605].
* [cite_start]**Quiero:** Acceder a una guía de uso de clasificación y marcar paquetes para trato preferencial[cite: 603, 606].
* [cite_start]**Para:** Los paquetes delicados o prioritarios sean manejados correctamente en el ecosistema[cite: 604, 607, 608].
* **Criterios de Aceptación:**
  1. [cite_start]El sistema permite agregar etiquetas o tags ("Frágil", "Prioridad", etc.) al registrar el paquete[cite: 609, 610].
  2. [cite_start]Se muestra un manual rápido contextual en forma de pop-up en la pantalla al interactuar con categorías específicas[cite: 611, 612].
  3. [cite_start]La etiqueta de impresión incluye visualmente los iconos de trato preferencial[cite: 613].
* [cite_start]**Detalles de Implementación:** Iconografía clara y diseño modal simplificado (UX/UI) para evitar demoras operativas en el ritmo de la bodega[cite: 616].

---

## 6. Diagramas del Sistema

### 6.1. [cite_start]Diagramas de Casos de Uso (UML) [cite: 16]

#### [cite_start]Historia de Usuario 1: Rastreo de Paquetes [cite: 33]
* [cite_start]**Actores:** Cliente (Iniciador) [cite: 35][cite_start], API de mapas (Secundario) [cite: 39][cite_start], Servidor de rastreo (Secundario)[cite: 47].
* [cite_start]**Caso de Uso Principal:** Rastrear paquete y visualizar ruta[cite: 38].
* **Flujos Alternativos / Excepciones:**
  * [cite_start]**FA-01:** Validar formato de número de rastreo[cite: 41, 42].
  * [cite_start]**FA-02:** Paquete no encontrado[cite: 43].
  * [cite_start]**FA-03:** Paquete ya entregado[cite: 46].
  * [cite_start]**EX-01:** Caído de servidor backend[cite: 40].

#### [cite_start]Historia de Usuario 5: Control de Estado de Flota Vehicular [cite: 48]
* [cite_start]**Actores:** Gerente [cite: 52][cite_start], Servidor de Base de Datos [cite: 55][cite_start], Sistema de Alertas[cite: 59].
* [cite_start]**Caso de Uso Principal:** Controlar estado de flota y gestionar mantenimientos[cite: 50].
* **Flujos Alternativos / Excepciones:**
  * [cite_start]**FA-01:** Visualizar dashboard con el listado de vehículos[cite: 54].
  * [cite_start]**FA-02:** Mostrar estado operativo (Activo, Inactivo, En Taller)[cite: 56].
  * [cite_start]**FA-03:** Guardar registro de kilometraje y fecha de mantenimiento[cite: 57, 58].
  * [cite_start]**EX-01:** Base de datos inaccesible o error de persistencia[cite: 53].

#### [cite_start]Historia de Usuario 6: Despacho Secuencial de Pedidos (Colas) [cite: 60]
* [cite_start]**Actores:** Sistema [cite: 61][cite_start], BD Logística [cite: 70][cite_start], Repartidor[cite: 73].
* [cite_start]**Caso de Uso Principal:** Gestionar el registro de envíos mediante estructura de cola[cite: 63].
* **Flujos Alternativos / Excepciones:**
  * [cite_start]**FA-01:** Insertar nuevos envíos al final de la cola logística[cite: 65].
  * [cite_start]**FA-02:** Asignar al repartidor extrayendo el primer elemento (FIFO)[cite: 67, 68].
  * [cite_start]**FA-03:** Actualizar la cola en tiempo real sin pérdida de datos[cite: 72].
  * [cite_start]**EX-01:** Desbordamiento de memoria o cola vacía[cite: 64].

---

### 6.2. [cite_start]Diagramas de Procesos de Negocio (BPMN) [cite: 24, 74]

#### [cite_start]Proceso de Confirmación de Entrega Segura [cite: 78]
Dividido en tres carriles (*Lanes*):
1. [cite_start]**Destinatario (Cliente):** Recibe el código y dicta el PIN al repartidor[cite: 76, 81, 82].
2. [cite_start]**Repartidor:** Llega al domicilio, solicita el código e ingresa el PIN en la aplicación de entregas[cite: 77, 84].
3. [cite_start]**Sistema Logístico (App/Backend):** Genera y envía el código OTP[cite: 79, 80]. [cite_start]Valida el código ingresado mediante una compuerta exclusiva[cite: 87]:
   * [cite_start]*Si es válido:* Confirma entrega y guarda registro en la BD de trazabilidad[cite: 92].
   * [cite_start]*Si el PIN es incorrecto:* Muestra mensaje de error[cite: 93, 94].
   * [cite_start]*Si el OTP está expirado:* Muestra alerta de expiración y solicita/genera nuevo OTP[cite: 90, 91].

#### [cite_start]Proceso de Control de Estado de Flota Vehicular [cite: 75]
Dividido en dos carriles (*Lanes*):
1. [cite_start]**Gerente:** Inicia por necesidad de verificar la flota[cite: 96, 97, 98]. [cite_start]Ingresa al módulo y revisa el estado[cite: 99, 101]. [cite_start]Toma una decisión en una compuerta[cite: 102]:
   * [cite_start]*No requiere mantenimiento:* Fin: Verificación completada[cite: 105, 110].
   * [cite_start]*Sí requiere mantenimiento:* Gestiona la orden de mantenimiento [cite: 103, 107] [cite_start]$\rightarrow$ Fin: Mantenimiento gestionado[cite: 111].
2. [cite_start]**Sistema:** Permite el ingreso al módulo y despliega el dashboard con datos actualizados[cite: 96, 100, 104].

#### [cite_start]Proceso de Notificación de Llegada de Envío [cite: 112, 115]
Dividido en tres carriles (*Lanes*):
1. [cite_start]**Sistema:** Detecta cambio de estado del paquete a "En destino", genera una alerta push y guarda la hora en el historial[cite: 116, 118, 119, 120].
2. [cite_start]**Cliente:** Recibe y revisa la notificación[cite: 114, 123, 126]. [cite_start]Evalúa disponibilidad[cite: 122]:
   * [cite_start]*Sí está disponible:* Se prepara para recibir el paquete[cite: 127, 128].
   * [cite_start]*No está disponible:* El repartidor procede al flujo de espera/reagendación[cite: 124, 137].
3. [cite_start]**Repartidor:** Llega con el paquete[cite: 113, 121]. [cite_start]Evalúa si el cliente llega a tiempo[cite: 134, 135]:
   * [cite_start]*Sí:* Registra la entrega exitosa $\rightarrow$ Fin: Entrega completada[cite: 130, 132, 133].
   * [cite_start]*No:* Reagenda la entrega del paquete [cite: 136, 138] [cite_start]$\rightarrow$ Fin: Entrega reagendada[cite: 140].

---

## [cite_start]7. Análisis de Causa-Raíz (Diagramas de Ishikawa) [cite: 168]

### 7.1. [cite_start]Fallas en la Gestión y Trazabilidad de Entregas [cite: 172]
* [cite_start]**Mano de Obra:** Falta de capacitación para el repartidor en el registro de fallos; operador sin acceso al historial de intentos de entrega[cite: 173, 174, 175].
* [cite_start]**Máquinas:** Ausencia de un módulo de trazabilidad integrado en el sistema informático básico; carencia de alertas automáticas ante entregas fallidas[cite: 179, 180, 181].
* [cite_start]**Materiales:** Información de contacto del cliente insuficiente o fragmentada; no existe un registro histórico de estados del paquete; datos de destino incorrectos[cite: 185, 186, 187, 188].
* [cite_start]**Métodos:** Inexistencia de un protocolo formalizado de reintentos de entrega; falta de alertas automáticas operacionales[cite: 176, 177].
* [cite_start]**Medio Ambiente:** Direcciones informales o no estandarizadas geográficamente; falta de disponibilidad horaria de los clientes en la última milla[cite: 182, 183, 184].
* [cite_start]**Medición:** Ausencia de reportes automáticos de entregas fallidas; no existen indicadores de desempeño (KPIs) logísticos; no se calcula de forma centralizada la tasa de fallos de entrega[cite: 189, 190, 191, 192].

### 7.2. [cite_start]Rezago en la Gestión Operativa Integral de las PyMEs Courier [cite: 198]
* [cite_start]**Mano de Obra:** Excesiva dependencia del personal administrativo para controlar y transcribir datos; falta de verificación automatizada del estado legal y licencias de los choferes[cite: 199, 200, 201].
* [cite_start]**Máquinas:** Inversión tecnológica enfocada únicamente en el canal de ventas y no en la optimización logística; uso generalizado de herramientas básicas y limitadas como hojas de cálculo manuales en Excel[cite: 205, 206, 207].
* [cite_start]**Materiales:** Datos operativos descentralizados, manuales y propensos a errores; sin historial estructurado para la gestión de incidencias o entregas fallidas; entregas vulnerables debido a la falta de validación de identidad en la recepción[cite: 211, 212, 213, 214].
* [cite_start]**Métodos:** Procesos logísticos ejecutados al 100% de forma tradicional o analógica; sin categorización ni protocolos estandarizados para el tratamiento de paquetes especiales o delicados[cite: 202, 203, 204].
* [cite_start]**Medio Ambiente:** Alta brecha tecnológica y de digitalización en el ecosistema empresarial de Ecuador; demanda del mercado global que supera drásticamente la capacidad de procesamiento operativo actual de las PyMEs[cite: 208, 209, 210].
* [cite_start]**Medición:** Falta de analítica avanzada y tableros de KPIs automatizados; sin trazabilidad ni notificaciones activas al cliente en tiempo real; falta de control sistemático sobre el estado mecánico y mantenimiento preventivo de la flota vehicular[cite: 215, 216, 217, 218].

### 7.3. [cite_start]Saturación Operativa de los Repartidores [cite: 222]
* [cite_start]**Mano de Obra:** Ausencia de criterios técnicos para una distribución equitativa de las cargas de trabajo cotidianas; falta de visibilidad y control sobre las horas laborales activas acumuladas[cite: 224, 225, 226].
* [cite_start]**Máquinas:** Ausencia de integración con APIs cartográficas o de mapas para optimizar los recorridos y secuencias de entrega; sin un sistema automatizado que calcule los tiempos estimados de ruta[cite: 231, 232, 233, 234].
* [cite_start]**Materiales:** Sin registro histórico centralizado de tiempos reales por ruta, sector o zona geográfica; ausencia de datos precisos sobre la capacidad cúbica o de carga máxima por vehículo; información de entregas pendientes dispersa, no centralizada ni visible[cite: 239, 240, 241, 242].
* [cite_start]**Métodos:** Asignación empírica de pedidos sin criterios algorítmicos de prioridad ni de capacidad del repartidor; falta de un protocolo claro de redistribución de envíos cuando un repartidor se encuentra saturado en ruta[cite: 227, 228, 229].
* [cite_start]**Medio Ambiente:** Presión del mercado por plazos de entrega cada vez más cortos e inmediatos; alta demanda estacional (temporadas altas) que desborda por completo la capacidad operativa estándar[cite: 235, 236, 237].
* [cite_start]**Medición:** Inexistencia de métricas de rendimiento individual por repartidor; ausencia de alertas proactivas en el sistema cuando un repartidor supera su límite seguro de carga máxima diaria; no se mide la fatiga del personal ni el cumplimiento estricto de las normativas de la jornada laboral[cite: 243, 244, 245, 246].

---

## [cite_start]8. Prototipo de Interfaz de Usuario (Figma) [cite: 250]

[cite_start]El prototipo interactivo simula los flujos de navegación para la **US-1 (Rastreo de Paquetes y Visualización de Rutas)**[cite: 254]. La aplicación está diseñada bajo principios de accesibilidad móvil y se compone de las siguientes pantallas clave:

1. [cite_start]**Estado Inicial (Procesado en Almacén):** Muestra el identificador de envío `TRK-8472001A` asignado al cliente Roberto Carlos[cite: 259, 275]. [cite_start]El indicador muestra que el paquete ha sido escaneado y la unidad de transporte vehicular `AB-123` está estacionada en el Almacén Norte con telemetría en 0 km/h ("Esperando")[cite: 264, 265, 270, 271, 274, 278, 279, 280]. [cite_start]La hora de llegada estimada se calcula para las 14:30 HRS[cite: 261, 264].
2. **Estado en Tránsito (En Ruta de Entrega):** El mapa interactivo traza la trayectoria en tiempo real. [cite_start]El vehículo se desplaza por la mitad de la ruta establecida a una velocidad constante de 45 km/h con estado de tráfico reportado como "Despejado"[cite: 292, 293, 301, 302, 303].
3. [cite_start]**Flujo de Excepción (Error de Conexión):** Si se pierde la comunicación con el servidor de rastreo, la aplicación bloquea la visualización del mapa y despliega un modal o pantalla completa de aviso con un botón de acción rápida destacado para "Reintentar Conexión"[cite: 312, 313, 314, 315].
4. [cite_start]**Estado Final (Paquete Entregado):** Una vez que el camión llega a las coordenadas de destino, la telemetría regresa a 0 km/h, el estado cambia a "Llegó" y se solicita la firma digital/PIN para dar por completado exitosamente el trayecto logístico[cite: 328, 336, 337, 338, 340].