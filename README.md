# Evaluacion Practica Unidad 2 — Programacion Orientada a Objetos (CDS-0201)

**Institucion:** ESPAM MFL • Carrera de Ingenieria en Desarrollo de Software (Modalidad En Linea)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Evaluacion Oficial:** Miercoles 02 de Diciembre de 2026  
**Ponderacion Parte Practica:** **3.00 puntos** (complemento a las 14 preguntas teoricas de 7.00 puntos = **10.00 puntos totales**)  
**Tiempo Total del Examen (Teoria + Practica):** **110 minutos**

---

## Importante sobre la Entrega

1. **Durante el examen (en los 110 minutos):** esta parte practica **NO solicita informe PDF**. La entrega practica del examen finaliza exclusivamente en su **repositorio de GitHub** con el codigo completado, las **3 incidencias (Issues)**, las **3 ramas**, los commits y los **Pull Requests hacia la rama `main`**.
2. **Respuesta obligatoria en la Pregunta 15 en Moodle:** al finalizar su flujo en GitHub, debe **pegar en el cuadro de respuesta de la Pregunta 15 en Moodle el enlace URL publico de su repositorio de GitHub** donde se encuentra el codigo de la practica (ej. `https://github.com/su-usuario/POO-EvalU2-Apellido-Nombre`). El docente calificara manualmente los **3.00 puntos** revisando dicho repositorio.
3. **Informe PDF posterior (segunda tarea en Moodle):** el informe PDF documentando esta practica podra subirse hasta el **Domingo 06 de Diciembre de 2026 a las 23:30**.
4. **Compilacion obligatoria en cada TODO:** cada `TODO` vive en su propio archivo `.java` para que el proyecto base y cada rama de forma independiente compilen y se ejecuten sin errores.

---

## Dominio Integrador de Unidad 2: Ordenes de Servicio Tecnico

El proyecto aplica los cuatro pilares de la Unidad 2 sobre un sistema de ordenes de servicio tecnico (`OrdenTrabajo`):
- **Interfaz (`Facturable`):** contrato comun de costo y resumen.
- **Herencia y Clase Abstracta (`ServicioBase`):** estado y logica compartida.
- **Polimorfismo y Sobreescritura (`ServicioPreventivo` y `ServicioCorrectivo`):** calculo especializado por subclase.
- **Composicion y Agregacion (`OrdenTrabajo` ◆── `LineaOrden` ◇── `Facturable`):** control de ciclo de vida de las lineas internas sin destruir los servicios agregados.

```text
eval_u2_poo_base/
├── .gitignore
├── README.md
└── src/
    ├── Facturable.java          # Provisto completo: interfaz contrato
    ├── ServicioBase.java        # Provisto completo: clase abstracta padre
    ├── ServicioPreventivo.java  # TODO 1 (Issue #1 - 1.00 pt): herencia y sobreescritura preventiva
    ├── ServicioCorrectivo.java  # TODO 2 (Issue #2 - 1.00 pt): polimorfismo correctivo por horas
    ├── LineaOrden.java          # Provisto completo: linea interna (composicion/agregacion)
    ├── OrdenTrabajo.java        # TODO 3 (Issue #3 - 1.00 pt): composicion y total polimorfico
    └── Main.java                # Provisto completo: pruebas en consola
```

---

## Compilacion y Ejecucion Local

Ejecute estos comandos desde la raiz del proyecto en su terminal (o ejecute `Main.java` desde VS Code / IntelliJ IDEA):

```bash
javac -d out src/*.java
java -cp out Main
```

En Windows PowerShell (si `src/*.java` no expande automaticamente):

```powershell
javac -d out src/Facturable.java src/ServicioBase.java src/ServicioPreventivo.java src/ServicioCorrectivo.java src/LineaOrden.java src/OrdenTrabajo.java src/Main.java
java -cp out Main
```

El proyecto base ya **compila y ejecuta** desde el primer minuto. Debe verificar la compilacion despues de resolver **cada `TODO`** antes de subir la rama.

---

## Flujo Obligatorio de Resolucion en Git y GitHub (Paso a Paso)

### Paso 1: Subir el codigo base a su repositorio en `main`
1. Cree un repositorio publico en su cuenta de GitHub llamado `POO-EvalU2-Apellido-Nombre`.
2. Inicialice Git en esta carpeta y suba la plantilla compilable a `main`:

```bash
git init
git branch -M main
git add .
git commit -m "chore: subir codigo base compilable evaluacion unidad 2 POO"
git remote add origin https://github.com/SU-USUARIO/POO-EvalU2-Apellido-Nombre.git
git push -u origin main
```

### Paso 2: Crear las 3 Incidencias (Issues) en GitHub
En la pestana **Issues** de su repositorio cree las siguientes 3 incidencias:
- **Issue #1:** `TODO 1: Implementar ServicioPreventivo (herencia y sobreescritura)`
- **Issue #2:** `TODO 2: Implementar ServicioCorrectivo (polimorfismo y calculo por horas)`
- **Issue #3:** `TODO 3: Implementar OrdenTrabajo (composicion LineaOrden y calculo polimorfico)`

### Paso 3: Resolver TODO 1 en rama propia y hacer Pull Request a `main`
```bash
git checkout -b feat/todo-1-servicio-preventivo
# 1. Completar src/ServicioPreventivo.java
javac -d out src/*.java
java -cp out Main
git add src/ServicioPreventivo.java
git commit -m "feat: implementar ServicioPreventivo (Closes #1)"
git push -u origin feat/todo-1-servicio-preventivo
```
En GitHub, abra un **Pull Request** desde `feat/todo-1-servicio-preventivo` hacia `main` escribiendo `Closes #1` y realice el merge a `main`.

### Paso 4: Resolver TODO 2 en rama propia y hacer Pull Request a `main`
```bash
git checkout main
git pull origin main
git checkout -b feat/todo-2-servicio-correctivo
# 1. Completar src/ServicioCorrectivo.java
javac -d out src/*.java
java -cp out Main
git add src/ServicioCorrectivo.java
git commit -m "feat: implementar ServicioCorrectivo (Closes #2)"
git push -u origin feat/todo-2-servicio-correctivo
```
En GitHub, abra un **Pull Request** desde `feat/todo-2-servicio-correctivo` hacia `main` escribiendo `Closes #2` y realice el merge a `main`.

### Paso 5: Resolver TODO 3 en rama propia y hacer Pull Request a `main`
```bash
git checkout main
git pull origin main
git checkout -b feat/todo-3-orden-trabajo
# 1. Completar src/OrdenTrabajo.java
javac -d out src/*.java
java -cp out Main
git add src/OrdenTrabajo.java
git commit -m "feat: implementar composicion y total en OrdenTrabajo (Closes #3)"
git push -u origin feat/todo-3-orden-trabajo
```
En GitHub, abra un **Pull Request** desde `feat/todo-3-orden-trabajo` hacia `main` escribiendo `Closes #3` y realice el merge a `main`.

---

## Detalle Tecnico de los 3 TODO a Resolver

### TODO 1 — `src/ServicioPreventivo.java` (Issue #1 • 1.00 pt)
1. En el constructor: `super(codigo, descripcion, tarifaBase);` y asignar `this.recargoInsumos = recargoInsumos >= 0 ? recargoInsumos : 0.0;`.
2. En `calcularCosto()`: retornar `tarifaBase + recargoInsumos`.
3. En `obtenerResumen()`: reutilizar `super.obtenerResumen()` + `" (Preventivo) $" + String.format(Locale.US, "%.2f", calcularCosto())`.
4. Al ejecutar solo TODO 1, `Servicio 1` mostrara `$50.00` (`35.0 + 15.0`).

### TODO 2 — `src/ServicioCorrectivo.java` (Issue #2 • 1.00 pt)
1. En el constructor: `super(codigo, descripcion, tarifaBase);` y asignar `horasManoObra` y `costoPorHora` validando `>= 0`.
2. En `calcularCosto()`: retornar `tarifaBase + (horasManoObra * costoPorHora)`.
3. En `obtenerResumen()`: reutilizar `super.obtenerResumen()` + `" (Correctivo) $" + String.format(Locale.US, "%.2f", calcularCosto())`.
4. Al ejecutar solo TODO 2, `Servicio 2` mostrara `$85.00` (`40.0 + 2 * 22.5`).

### TODO 3 — `src/OrdenTrabajo.java` (Issue #3 • 1.00 pt)
1. En `agregarServicio(Facturable servicio, int cantidad)`:
   - Validar `if (servicio == null || cantidad <= 0) return;`.
   - Instanciar internamente `lineas.add(new LineaOrden(servicio, cantidad));` (aplicando **Composicion**).
2. En `calcularTotal()`:
   - Acumular `linea.calcularSubtotal()` recorriendo `lineas` de forma polimorfica mediante la interfaz `Facturable`.
3. Con los 3 TODO integrados en `main`, la orden suma `($50.00 x 2) + ($85.00 x 1) = $185.00`.

---

## Salida Esperada en Consola (Proyecto Completo Integrado)

```text
Servicio 1: SRV-01 - Mantenimiento Calibracion (Preventivo) $50.00
Servicio 2: SRV-02 - Reparacion Placa Control (Correctivo) $85.00
Orden OT-2026-01 | Cliente: Planta Procesadora | Lineas: 2
 - SRV-01 - Mantenimiento Calibracion (Preventivo) $50.00 x2 -> $100.00
 - SRV-02 - Reparacion Placa Control (Correctivo) $85.00 x1 -> $85.00
Total Orden: $185.00
```

---

## Lista de Verificacion Antes de Finalizar el Examen

- [ ] Codigo base subido originalmente en `main`.
- [ ] **Issue #1**, **Issue #2** e **Issue #3** creados en GitHub.
- [ ] Tres ramas creadas desde `main`, cada una compilando sin errores de manera autonoma.
- [ ] **Pull Requests** hacia `main` creados y vinculados con `Closes #1`, `Closes #2` y `Closes #3`.
- [ ] El proyecto completo imprime el total exacto `Total Orden: $185.00`.
- [ ] **Enlace URL de su repositorio GitHub pegado como respuesta en la Pregunta 15 de Moodle** antes de enviar el cuestionario.
- [ ] Recuerde subir el **Informe PDF** en la segunda tarea de Moodle hasta el **Domingo 06 de Diciembre de 2026 a las 23:30**.
