# Guía de Pruebas Paso a Paso - Mejoras SIGL

Esta guía te ayudará a comprobar que todas las tareas implementadas funcionan correctamente. Para iniciar el programa, ejecuta en la terminal desde la raíz del proyecto:
```bash
java -cp "src" com.gardentwelve.app.Main
```
*(Opcional: puedes usar `--demo` al final para cargar los datos en memoria si prefieres no usar los CSV aún).*

---

## Tarea 10: Botón Cerrar Sesión (Probaremos esto entre tareas)
**Objetivo:** Verificar que el botón permite cambiar de cuenta sin cerrar la aplicación.
1. Al iniciar la aplicación, entra con una cuenta de administrador (ej: `admin1` / `pass123`).
2. Verifica que en la esquina superior derecha (junto a "ADMIN") aparezca el botón rojo **"Cerrar Sesion"**.
3. Haz clic en él. Deberías volver inmediatamente a la pantalla de Login (y los datos se guardarán automáticamente en CSV).
4. Vuelve a iniciar sesión, esta vez como cliente (ej: `1711111111` / `pass111`) y comprueba que también tiene el botón. Repite el proceso con un repartidor (ej: `1722222222` / `pass222`).

---

## Tarea 3: Modelo Vehículo y Módulo de Flota
**Objetivo:** Verificar la asignación, edición y guardado de los vehículos de cada repartidor.
1. Inicia sesión como **Administrador**.
2. En el menú izquierdo, navega a la sección **"Flota Vehicular"**.
3. Verás la tabla con las columnas: `Placa`, `Modelo`, `Km`, `Mantenimiento` y `Estado Vehiculo`. (Por defecto dirá "N/A" si no hay asignados).
4. Selecciona un repartidor en la tabla y presiona el botón naranja **"Editar Vehiculo"**.
5. Llena el formulario (ej: Placa: *PBB-1234*, Tipo: *Furgoneta*, Modelo: *Chevrolet*, Kilometraje: *12500*, Estado: *ACTIVO*) y acéptalo.
6. La tabla deberá actualizarse inmediatamente mostrando los datos del vehículo.
7. Opcional: Navega al **"Dashboard"** (Panel General) y observa que en la tabla "Estado de Flota Vehicular" ahora también aparece la placa del vehículo.
8. **Prueba de Persistencia:** Presiona "Cerrar Sesión" y vuelve a ingresar como Administrador, ve a "Flota Vehicular" y constata que el vehículo sigue asignado gracias al archivo `vehiculos.csv`.

---

## Tarea 8: Simulación Legal Externa (API ANT con CSV)
**Objetivo:** Verificar que la validación legal cruza datos con el archivo de simulación `ant_data.csv`.
1. Como **Administrador**, navega a **"Verificacion Legal"**.
2. Verás una tabla resumen, donde se indica el estado cruzado con la ANT (VIGENTE, ANTECEDENTES o LICENCIA CADUCADA).
3. Escribe en el buscador la cédula `1733333333` (repartidor hardcodeado en la simulación) y presiona **"Verificar"**.
   - El resultado debe decir que está **RECHAZADO por Antecedentes** en letras rojas.
4. Escribe la cédula `1744444444` y presiona **"Verificar"**.
   - El resultado debe decir que está **CADUCADO** (puesto que en el mock data su vigencia es 2021).
5. Escribe la cédula `1722222222` y presiona **"Verificar"**.
   - Debería salir **VIGENTE / SIN NOVEDAD** en verde.

---

## Tarea 4: Algoritmo Dijkstra en Saturación Horaria
**Objetivo:** Verificar que el cálculo de horas de ruta ya no es estático sino dinámico.
1. Inicia sesión como **Repartidor** (por ejemplo, con usuario `1722222222` / `pass222`).
2. Navega en el menú a **"Prevención de Saturacion"**.
3. Deberías ver tus métricas de entregas y "HORAS ESTIMADAS DE RUTA".
4. Este valor ahora se calcula utilizando el peso de las aristas del grafo desde `Iñaquito` hacia las parroquias destino de los envíos que tienes asignados, sumándole 1 hora base. (Ej: si los destinos te suman 120 minutos en distancias de Dijkstra, el total dirá `3.0 h`).

---

## Tarea 1: Notificaciones Push con Persistencia (CSV)
**Objetivo:** Verificar que al marcar un pedido como "Entregado", el cliente recibe un aviso en su app.
1. Ingresa como **Repartidor** y navega a **"Mis Entregas"**.
2. Toma cualquier envío asignado y presiona **"Cambiar Estado"**.
3. Cámbiador el estado a **"EN_DESTINO"**. (Al hacer esto internamente se genera una `Notificacion` y se guarda en `notificaciones.csv`).
4. Haz clic en **Cerrar Sesión**.
5. Ingresa como **Cliente** usando la cédula del cliente al que le acabas de entregar el paquete (Si usaste los datos base, es probable que la cédula sea `1711111111` / `pass111`).
6. Apenas abras la sesión y estés en la vista principal, **debería saltar un Pop-Up (Dialog)** informándote: "Su paquete ha llegado al destino...".
7. Además, el aviso quedará persistido en `notificaciones.csv`.
