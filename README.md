# 🧠 Evaluación Formativa semana 7(actualización) – Desarrollo Orientado a Objetos I 

## 👤 Autor del proyecto 
- **Nombre completo:** Fernando Maturana Arquero 
- **Carrera:** Analista Programador Computacional 
- **Sede:** Online
- ## 📘 Descripción general del sistema

Este proyecto corresponde a la actividad formativa de la **Semana 7** de la asignatura **Desarrollo Orientado a Objetos I**. Se trata de un sistema orientado a objetos desarrollado en **Java**, cuyo objetivo es modelar la jerarquía de servicios turísticos de la agencia **Llanquihue Tour**.

El sistema permite representar distintos tipos de servicios turísticos ofrecidos por la agencia:

- **Ruta Gastronómica**
- **Paseo Lacustre**
- **Excursión Cultural**

Todos ellos heredan de la clase base `ServicioTuristico`, lo que permite tratarlos de manera uniforme mediante polimorfismo.

Durante la **Semana 7** se incorporaron los siguientes conceptos:

- **Sobrescritura de métodos**: se añadió el método `mostrarInformacion()` en la superclase y se sobrescribió en cada subclase.
- **Colecciones genéricas**: se utiliza una `List<ServicioTuristico>` para almacenar y recorrer los servicios.
- **Polimorfismo**: se invoca `mostrarInformacion()` desde referencias de tipo `ServicioTuristico`, permitiendo que cada objeto ejecute su propia versión del método.
- **Escalabilidad**: el sistema está preparado para agregar nuevas subclases sin modificar el código existente.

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
git clone https://github.com/Matulink/LlanquihueTourS6.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Verifica que los archivos `.txt` estén correctamente ubicados.

4. Ejecuta el archivo `Main.java` desde el paquete `ui`.

5. Sigue las instrucciones en consola o en la interfaz gráfica (si corresponde).


---
**Repositorio GitHub:**  https://github.com/Matulink/LlanquihueTourS6.git
**Fecha de entrega:**  07/12/2026
