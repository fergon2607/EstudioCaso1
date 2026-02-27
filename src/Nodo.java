public class Nodo {
    private String nombreRutina;
    private String tipoRetorno;
    private Nodo siguiente;

    public Nodo() {}

    public Nodo(String nombreRutina, String tipoRetorno) {
        this.nombreRutina = nombreRutina;
        this.tipoRetorno = tipoRetorno;
        this.siguiente = null;
    }

    public String getNombreRutina() {
        return nombreRutina;
    }

    public String getTipoRetorno() {
        return tipoRetorno;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }

    @Override
    public String toString() {
        return nombreRutina + " : " + tipoRetorno;
    }
}