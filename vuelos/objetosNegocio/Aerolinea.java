package ec.edu.uce.vuelos.objetosNegocio;

public class Aerolinea {

    private String idAerolinea;
    private String nombre;

    public Aerolinea(String idAerolinea, String nombre) {
        this.idAerolinea = idAerolinea;
        this.nombre = nombre;
    }

    public Aerolinea(String idAerolinea) {
        this(idAerolinea, null);
    }

    public String getIdAerolinea() {
        return idAerolinea;
    }

    public void setIdAerolinea(String idAerolinea) {
        this.idAerolinea = idAerolinea;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Aerolinea that = (Aerolinea) o;

        return idAerolinea != null ? idAerolinea.equals(that.idAerolinea) : that.idAerolinea == null;
    }

    @Override
    public int hashCode() {
        return idAerolinea != null ? idAerolinea.hashCode() : 0;
    }

    @Override
    public String toString() {
        return idAerolinea + ", " + nombre;
    }
}


