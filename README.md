# 🧠 Evaluación Formativa semana 6 – Desarrollo Orientado a Objetos I 

## 👤 Autor del proyecto 
- **Nombre completo:** Fernando Maturana Arquero 
- **Carrera:** Analista Programador Computacional 
- **Sede:** Online
- ## 📘 Descripción general del sistema

Este proyecto corresponde a la actividad formativa de la **Semana 6** de la asignatura **Desarrollo Orientado a Objetos I**. Se trata de un sistema orientado a objetos desarrollado en **Java**, cuyo objetivo es modelar la jerarquía de servicios turísticos de la agencia **Llanquihue Tour**.

La problemática abordada requiere una estructura flexible que permita representar distintos tipos de servicios (rutas gastronómicas, paseos lacustres y excursiones culturales) que comparten información básica (nombre y duración), pero que también poseen atributos propios según su categoría. Para ello, se ha diseñado una jerarquía de clases que aplica los principios de **herencia simple**, **reutilización de código**, **sobrescritura de métodos** (`toString()`) y **composición entre clases**, permitiendo a futuro ampliar el sistema con nuevos tipos de servicios.

## 🧱 Estructura general del proyecto 
```plaintext
src/
├── model/          # Jerarquía de clases del dominio
│   ├── ServicioTuristico.java
│   ├── RutaGastronomica.java
│   ├── PaseoLacustre.java
│   └── ExcursionCultural.java
├── data/           # Clase gestora para crear instancias de prueba
│   └── GestorServicios.java
└── ui/             # Clase principal con el método main
    └── Main.java

````

## ⚙️ Instrucciones para clonar y ejecutar el proyecto
1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/Matulink/LlanquihueTourApp.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Verifica que los archivos `.txt` estén correctamente ubicados.

4. Ejecuta el archivo `Main.java` desde el paquete `ui`.

5. Sigue las instrucciones en consola o en la interfaz gráfica (si corresponde).


---
**Repositorio GitHub:**  https://github.com/Matulink/LlanquihueTourApp.git
**Fecha de entrega:**  30/11/2026
