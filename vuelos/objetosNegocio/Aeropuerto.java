package ec.edu.uce.vuelos.objetosNegocio;

public class Aeropuerto {

    private String idAeropuerto;
    private String nombre;
    private String codigoIATA;
    private Ciudad ciudad;

    public Aeropuerto(String idAeropuerto, String nombre, String codigoIATA, Ciudad ciudad) {
        this.idAeropuerto = idAeropuerto;
        this.nombre = nombre;
        this.codigoIATA = codigoIATA;
        this.ciudad = ciudad;
    }

    public Aeropuerto(String idAeropuerto) {
        this(idAeropuerto, null, null, null);
    }

    public String getIdAeropuerto() {
        return idAeropuerto;
    }

    public void setIdAeropuerto(String idAeropuerto) {
        this.idAeropuerto = idAeropuerto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigoIATA() {
        return codigoIATA;
    }

    public void setCodigoIATA(String codigoIATA) {
        this.codigoIATA = codigoIATA;
    }

    public Ciudad getCiudad() {
        return ciudad;
    }

    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Aeropuerto that = (Aeropuerto) o;

        return idAeropuerto != null ? idAeropuerto.equals(that.idAeropuerto) : that.idAeropuerto == null;
    }

    @Override
    public int hashCode() {
        return idAeropuerto != null ? idAeropuerto.hashCode() : 0;
    }

    @Override
    public String toString() {
        return idAeropuerto + ", " + nombre + " (" + codigoIATA + "), " + ciudad;
    }
}


