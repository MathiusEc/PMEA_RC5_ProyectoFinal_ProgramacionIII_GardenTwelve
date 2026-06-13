# AGENTS.md — Garden Twelve SIGL

## Build (raw javac, no Maven/Gradle)

```bash
# compile everything
javac -d bin src/com/gardentwelve/app/Main.java src/com/gardentwelve/model/*.java src/com/gardentwelve/model/estructuras/*.java src/com/gardentwelve/model/util/*.java

# run
java -cp bin com.gardentwelve.app.Main
```

## Package layout

```
src/com/gardentwelve/app/Main.java           # entry point: console menu
src/com/gardentwelve/model/                   # domain classes
src/com/gardentwelve/model/estructuras/       # data structures (Cola, Pila, Mapa, ListaClientes)
src/com/gardentwelve/model/util/              # utility classes (DateUtils, Validator)
```

Domain classes (Cliente, Envio, Paquete, Repartidor, IntentoFallido, EstadoEnvio, EstadoRepartidor) live in `model/`. Data structures (Cola, Pila, Mapa, ListaClientes) are in `model/estructuras/`. Utilities (DateUtils, Validator) are in `model/util/`.

## Code conventions

- **Spanish naming** for classes, methods, vars (Cola, Pila, Mapa, encolar, desencolar, apilar, desapilar)
- **JavaDoc sections** use exact headers:
  ```
  /** Attribute declaration */
  /** Constructors & Destructors */
  /** Getters & Setters */
  /** Specific Methods of <ClassName> class */
  ```
- **BigO** documented in every method's JavaDoc (e.g., `Complejidad: O(1) - operacion constante`)
- No Javadoc `@param`/`@return` required (but present on some methods)

## Data structures (Progra III focus)

| Class | Structure | Complexity |
|-------|-----------|------------|
| `Cola` | Queue (LinkedList) | enqueue O(1), dequeue O(1) |
| `Pila` | Stack | push O(1), pop O(1) |
| `Mapa` | HashMap<String, Paquete> | get/put O(1) avg |
| `ListaClientes` | HashMap<String, Cliente> + ArrayList<Cliente> | search O(1), list O(1) |

## Testing

Manual only — no JUnit. All test flows go through `Main.java` console menu:

- **FIFO**: option 1 (encolar) → 2 (desencolar) — verify order
- **LIFO**: option 3 (apilar) → 4 (desapilar) — verify reverse order
- **HashMap**: option 5 (register) → 6 (search by guia)
- **Lista**: option 7 (register client) → 8 (search by cedula) → 9 (list all)

## Git

- Branch `main` is active work branch; `jamesxd` and `mathius` are source branches.
- Remote: `origin` → GitHub (`MathiusEc/PMEA_RC5_ProyectoFinal_ProgramacionIII_GardenTwelve`)
- Source folder `src/` is the only content root (IntelliJ .iml confirms).
- `bin/` and `out/` are gitignored (compiled classes).
