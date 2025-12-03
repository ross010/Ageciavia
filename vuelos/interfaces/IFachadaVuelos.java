package ec.edu.uce.vuelos.interfaces;

import ec.edu.uce.excepciones.FachadaException;
import ec.edu.uce.vuelos.objetosNegocio.Aerolinea;
import ec.edu.uce.vuelos.objetosNegocio.Aeropuerto;
import ec.edu.uce.vuelos.objetosNegocio.Asiento;
import ec.edu.uce.vuelos.objetosNegocio.Ciudad;
import ec.edu.uce.vuelos.objetosNegocio.Pais;
import ec.edu.uce.vuelos.objetosNegocio.Reserva;
import ec.edu.uce.vuelos.objetosNegocio.Usuario;
import ec.edu.uce.vuelos.objetosNegocio.Vuelo;

import java.util.ArrayList;

/**
 * Fachada para el dominio de reservaciones de vuelos.
 * La idea es mantener la misma filosofía que {@code IFachada} del
 * proyecto "Amante de la Música": una interfaz sencilla que oculte
 * el detalle de la capa de persistencia basada en arreglos/listas.
 */
public interface IFachadaVuelos {

    // --- CRUD BÁSICO ---

    Usuario obten(Usuario usuario) throws FachadaException;
    void agrega(Usuario usuario) throws FachadaException;
    void actualiza(Usuario usuario) throws FachadaException;
    void elimina(Usuario usuario) throws FachadaException;

    Vuelo obten(Vuelo vuelo) throws FachadaException;
    void agrega(Vuelo vuelo) throws FachadaException;
    void actualiza(Vuelo vuelo) throws FachadaException;
    void elimina(Vuelo vuelo) throws FachadaException;

    Reserva obten(Reserva reserva) throws FachadaException;
    void agrega(Reserva reserva) throws FachadaException;
    void actualiza(Reserva reserva) throws FachadaException;
    void elimina(Reserva reserva) throws FachadaException;

    // --- CONSULTAS ---

    ArrayList<Vuelo> consultarVuelos() throws FachadaException;
    ArrayList<Vuelo> consultarVuelosOrigenDestino(Ciudad origen, Ciudad destino) throws FachadaException;
    ArrayList<Vuelo> consultarVuelosAeropuerto(Aeropuerto aeropuerto) throws FachadaException;
    ArrayList<Vuelo> consultarVuelosAerolinea(Aerolinea aerolinea) throws FachadaException;

    ArrayList<Reserva> consultarReservasUsuario(Usuario usuario) throws FachadaException;

    ArrayList<Pais> consultarPaises() throws FachadaException;
    ArrayList<Ciudad> consultarCiudadesPais(Pais pais) throws FachadaException;
    ArrayList<Aeropuerto> consultarAeropuertosCiudad(Ciudad ciudad) throws FachadaException;

    ArrayList<Asiento> consultarAsientosDisponibles(Vuelo vuelo) throws FachadaException;
}


