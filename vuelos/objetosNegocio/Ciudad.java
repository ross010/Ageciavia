package ec.edu.uce.vuelos.objetosNegocio;

public class Ciudad {

    private String idCiudad;
    private String nombre;
    private Pais pais;

    public Ciudad(String idCiudad, String nombre, Pais pais) {
        this.idCiudad = idCiudad;
        this.nombre = nombre;
        this.pais = pais;
    }

    public Ciudad(String idCiudad) {
        this(idCiudad, null, null);
    }

    public String getIdCiudad() {
        return idCiudad;
    }

    public void setIdCiudad(String idCiudad) {
        this.idCiudad = idCiudad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Ciudad ciudad = (Ciudad) o;

        return idCiudad != null ? idCiudad.equals(ciudad.idCiudad) : ciudad.idCiudad == null;
    }

    @Override
    public int hashCode() {
        return idCiudad != null ? idCiudad.hashCode() : 0;
    }

    @Override
    public String toString() {
        return idCiudad + ", " + nombre + ", " + pais;
    }
}


