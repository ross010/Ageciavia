package ec.edu.uce.vuelos.fachadas;

import ec.edu.uce.excepciones.FachadaException;
import ec.edu.uce.excepciones.PersistenciaException;
import ec.edu.uce.vuelos.interfaces.IFachadaVuelos;
import ec.edu.uce.vuelos.objetosNegocio.*;
import ec.edu.uce.vuelos.persistencia.Reservas;
import ec.edu.uce.vuelos.persistencia.Usuarios;
import ec.edu.uce.vuelos.persistencia.Vuelos;

import java.util.ArrayList;

/**
 * Implementación de la fachada para el dominio de vuelos,
 * análoga a {@code FachadaArreglos} del proyecto Amante de la Música.
 */
public class FachadaVuelosArreglos implements IFachadaVuelos {

    private final Usuarios catalogoUsuarios;
    private final Vuelos catalogoVuelos;
    private final Reservas catalogoReservas;

    public FachadaVuelosArreglos() {
        this.catalogoUsuarios = new Usuarios();
        this.catalogoVuelos = new Vuelos();
        this.catalogoReservas = new Reservas();
    }

    // --- USUARIOS ---

    @Override
    public Usuario obten(Usuario usuario) throws FachadaException {
        return catalogoUsuarios.obten(usuario);
    }

    @Override
    public void agrega(Usuario usuario) throws FachadaException {
        try {
            if (catalogoUsuarios.obten(usuario) != null) {
                throw new FachadaException("Usuario repetido");
            }
            catalogoUsuarios.agrega(usuario);
        } catch (PersistenciaException e) {
            throw new FachadaException("No se puede agregar el usuario", e);
        }
    }

    @Override
    public void actualiza(Usuario usuario) throws FachadaException {
        try {
            catalogoUsuarios.actualiza(usuario);
        } catch (PersistenciaException e) {
            throw new FachadaException("No se puede actualizar el usuario", e);
        }
    }

    @Override
    public void elimina(Usuario usuario) throws FachadaException {
        try {
            catalogoUsuarios.elimina(usuario);
        } catch (PersistenciaException e) {
            throw new FachadaException("No se puede eliminar el usuario", e);
        }
    }

    // --- VUELOS ---

    @Override
    public Vuelo obten(Vuelo vuelo) throws FachadaException {
        return catalogoVuelos.obten(vuelo);
    }

    @Override
    public void agrega(Vuelo vuelo) throws FachadaException {
        try {
            if (catalogoVuelos.obten(vuelo) != null) {
                throw new FachadaException("Vuelo repetido");
            }
            catalogoVuelos.agrega(vuelo);
        } catch (PersistenciaException e) {
            throw new FachadaException("No se puede agregar el vuelo", e);
        }
    }

    @Override
    public void actualiza(Vuelo vuelo) throws FachadaException {
        try {
            catalogoVuelos.actualiza(vuelo);
        } catch (PersistenciaException e) {
            throw new FachadaException("No se puede actualizar el vuelo", e);
        }
    }

    @Override
    public void elimina(Vuelo vuelo) throws FachadaException {
        try {
            catalogoVuelos.elimina(vuelo);
        } catch (PersistenciaException e) {
            throw new FachadaException("No se puede eliminar el vuelo", e);
        }
    }

    // --- RESERVAS ---

    @Override
    public Reserva obten(Reserva reserva) throws FachadaException {
        return catalogoReservas.obten(reserva);
    }

    @Override
    public void agrega(Reserva reserva) throws FachadaException {
        try {
            if (catalogoReservas.obten(reserva) != null) {
                throw new FachadaException("Reserva repetida");
            }
            catalogoReservas.agrega(reserva);
        } catch (PersistenciaException e) {
            throw new FachadaException("No se puede agregar la reserva", e);
        }
    }

    @Override
    public void actualiza(Reserva reserva) throws FachadaException {
        try {
            catalogoReservas.actualiza(reserva);
        } catch (PersistenciaException e) {
            throw new FachadaException("No se puede actualizar la reserva", e);
        }
    }

    @Override
    public void elimina(Reserva reserva) throws FachadaException {
        try {
            catalogoReservas.elimina(reserva);
        } catch (PersistenciaException e) {
            throw new FachadaException("No se puede eliminar la reserva", e);
        }
    }

    // --- CONSULTAS ---

    @Override
    public ArrayList<Vuelo> consultarVuelos() {
        return catalogoVuelos.lista();
    }

    @Override
    public ArrayList<Vuelo> consultarVuelosOrigenDestino(Ciudad origen, Ciudad destino) {
        Aeropuerto dummyOrigen = new Aeropuerto("ORIGEN_TMP", null, null, origen);
        Aeropuerto dummyDestino = new Aeropuerto("DESTINO_TMP", null, null, destino);
        return catalogoVuelos.listaOrigenDestino(dummyOrigen, dummyDestino);
    }

    @Override
    public ArrayList<Vuelo> consultarVuelosAeropuerto(Aeropuerto aeropuerto) {
        return catalogoVuelos.listaAeropuerto(aeropuerto);
    }

    @Override
    public ArrayList<Vuelo> consultarVuelosAerolinea(Aerolinea aerolinea) {
        return catalogoVuelos.listaAerolinea(aerolinea);
    }

    @Override
    public ArrayList<Reserva> consultarReservasUsuario(Usuario usuario) {
        return catalogoReservas.listaUsuario(usuario);
    }

    @Override
    public ArrayList<Pais> consultarPaises() {
        // Para mantener el ejemplo simple, esta fachada no mantiene catálogos
        // de países/ciudades/aeropuertos. Se podrían agregar repositorios
        // específicos siguiendo el mismo patrón que Usuarios/Vuelos/Reservas.
        return new ArrayList<>();
    }

    @Override
    public ArrayList<Ciudad> consultarCiudadesPais(Pais pais) {
        return new ArrayList<>();
    }

    @Override
    public ArrayList<Aeropuerto> consultarAeropuertosCiudad(Ciudad ciudad) {
        return new ArrayList<>();
    }

    @Override
    public ArrayList<Asiento> consultarAsientosDisponibles(Vuelo vuelo) {
        return new ArrayList<>(vuelo.obtenerAsientosDisponibles());
    }
}


