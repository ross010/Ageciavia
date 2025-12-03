package ec.edu.uce.vuelos.persistencia;

import ec.edu.uce.excepciones.PersistenciaException;
import ec.edu.uce.vuelos.objetosNegocio.Usuario;

public class Usuarios extends RepositorioBase<Usuario> {

    public Usuarios() {
        super();
    }

    @Override
    public void agrega(Usuario usuario) throws PersistenciaException {
        // aquí se podría validar unicidad por idPersona, etc.
        super.agrega(usuario);
    }
}


