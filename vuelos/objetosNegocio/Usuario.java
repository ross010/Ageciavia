package ec.edu.uce.vuelos.objetosNegocio;

/**
 * Usuario del sistema de reservaciones (pasajero),
 * asociado a su información de identificación y pasaporte.
 */
public class Usuario extends Identificacion {

    private Pasaporte pasaporte;

    public Usuario(String idPersona, String nombre, String correo, String clave, Pasaporte pasaporte) {
        super(idPersona, nombre, correo, clave);
        this.pasaporte = pasaporte;
    }

    public Usuario(String idPersona) {
        super(idPersona);
    }

    public Pasaporte getPasaporte() {
        return pasaporte;
    }

    public void setPasaporte(Pasaporte pasaporte) {
        this.pasaporte = pasaporte;
    }
}


