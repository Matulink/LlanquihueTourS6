package model;
//Clase base con los atributos `nombre` y `duracionHoras`.
public class ServicioTuristico {
    private String nombre;
    private int duracionHoras;

    public ServicioTuristico(String nombre, int duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;}

    public String getNombre() {
        return nombre;}

    public void setNombre(String nombre) {
        this.nombre = nombre;}

    public int getDuracionHoras() {
        return duracionHoras;}

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;}

    public String mostrarInformacion() {
        return "Nombre: " + nombre + ", Duración: " + duracionHoras + " horas";
    }

    @Override
    public String toString() {
        return mostrarInformacion();
    }
}