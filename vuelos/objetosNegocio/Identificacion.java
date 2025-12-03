package ec.edu.uce.vuelos.objetosNegocio;

/**
 * Representa los datos de identificación básicos de una persona,
 * siguiendo el diagrama de clases del sistema de reservación de vuelos.
 */
public class Identificacion {

    private String idPersona;
    private String nombre;
    private String correo;
    private String clave;

    public Identificacion(String idPersona, String nombre, String correo, String clave) {
        this.idPersona = idPersona;
        this.nombre = nombre;
        this.correo = correo;
        this.clave = clave;
    }

    public Identificacion(String idPersona) {
        this(idPersona, null, null, null);
    }

    public Identificacion() {
    }

    public String getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(String idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Identificacion that = (Identificacion) o;

        return idPersona != null ? idPersona.equals(that.idPersona) : that.idPersona == null;
    }

    @Override
    public int hashCode() {
        return idPersona != null ? idPersona.hashCode() : 0;
    }

    @Override
    public String toString() {
        return idPersona + ", " + nombre + ", " + correo;
    }
}


