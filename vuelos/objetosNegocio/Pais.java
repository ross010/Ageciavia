package ec.edu.uce.vuelos.objetosNegocio;

public class Pais {

    private String idPais;
    private String nombre;
    private String continente;

    public Pais(String idPais, String nombre, String continente) {
        this.idPais = idPais;
        this.nombre = nombre;
        this.continente = continente;
    }

    public Pais(String idPais) {
        this(idPais, null, null);
    }

    public String getIdPais() {
        return idPais;
    }

    public void setIdPais(String idPais) {
        this.idPais = idPais;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContinente() {
        return continente;
    }

    public void setContinente(String continente) {
        this.continente = continente;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Pais pais = (Pais) o;

        return idPais != null ? idPais.equals(pais.idPais) : pais.idPais == null;
    }

    @Override
    public int hashCode() {
        return idPais != null ? idPais.hashCode() : 0;
    }

    @Override
    public String toString() {
        return idPais + ", " + nombre + ", " + continente;
    }
}


