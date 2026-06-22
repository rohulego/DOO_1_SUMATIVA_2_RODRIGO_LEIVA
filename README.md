![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Actividad Sumativa 2 Semana 5 – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Rodrigo Humberto Leiva Gómez
- **Sección:** 001_A
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Virtual 

---

## 📘 Descripción general del sistema
Este proyecto corresponde a la Actividad Sumativa 2 de la asignatura *Desarrollo Orientado a Objetos I* correspondiente a la semana 3.
En esta ocasión nos centramos en la organización modular utilizando una estructura de datos propia.
Principalmente, organizamos la información de la empresa con un archivo de texto como cinco atributos separados con comas (,) y utilizamos un gestor de datos para leer este archivo, agregarlos a una lista para poder recorrerla, mostrarno toda la información.
Además, este programa nos permite filtrar por atributo, osea, mostrar en pantalla que tour corresponde al tipo buscado o al guía a cargo.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 src/
├── app/         # Clase principal con el método Main
├── model/       # Clases de dominio (Recorridos, Empleado, Rut)
├── service/     # Clases de gestión de datos (GestorDatos)
````
La clase Recorrido define cinco atributos: ruta, tipo, valor y guía (nombre del guia a cargo y rut) Además, el atributo guía esta en relación de composición con la clase Empleado que define el nombre del guía y su rut. 
Adicionalmente, el atributo rut en la clase Empleado esta en relación de composición con la clase Rut permitiendo validación.
Nuestro archivo de texto donde guardamos toda la información es leida por nuestra clase GestorDatos identificando cada valor separado por coma (,) para asi construir nuestra lista.
Al construir la lista con estas cinco variables, mediante nuestro Main podemos recorrer el archivo mostrando todos los tours disponibles y nos permite filtrar.
En este caso, como ejemplo, filtramos por tipo de tour, nombre del guia a cargo y rut del guía a cargo.

---



## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
https://github.com/rohulego/DOO_1_SUMATIVA_2_RODRIGO_LEIVA.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Verifica que los archivos `.txt` estén correctamente ubicados.

4. Ejecuta el archivo `Main.java` desde el paquete `app`.

5. Sigue las instrucciones en consola o en la interfaz gráfica (si corresponde).


---

**Repositorio GitHub:** \[https://github.com/rohulego/DOO_1_SUMATIVA_2_RODRIGO_LEIVA]
**Fecha de entrega:** \[22/06/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Sumativa 2
