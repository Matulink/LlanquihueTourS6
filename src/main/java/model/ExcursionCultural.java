package model;
//Hereda de `ServicioTuristico` y agrega `lugarHistorico`.
public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;}

    public String getLugarHistorico() {
        return lugarHistorico;}

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;}

    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + ", Lugar histórico: " + lugarHistorico;
    }
}