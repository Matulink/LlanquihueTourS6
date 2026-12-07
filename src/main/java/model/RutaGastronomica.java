package model;
//Hereda de `ServicioTuristico` y agrega `numeroDeParadas`.
public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;}

    public int getNumeroDeParadas() {
        return numeroDeParadas;}

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;}

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + ", Número de paradas: " + numeroDeParadas;
    }
}