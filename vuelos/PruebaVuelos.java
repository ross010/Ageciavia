package ec.edu.uce.vuelos;

import ec.edu.uce.excepciones.FachadaException;
import ec.edu.uce.objetosServicio.Fecha;
import ec.edu.uce.vuelos.fachadas.FachadaVuelosArreglos;
import ec.edu.uce.vuelos.interfaces.IFachadaVuelos;
import ec.edu.uce.vuelos.objetosNegocio.*;

import java.util.ArrayList;

/**
 * Clase de prueba análoga a {@code Prueba3} del proyecto Amante de la Música,
 * pero usando el dominio de reservaciones de vuelos.
 */
public class PruebaVuelos {

    public static void main(String[] args) {

        IFachadaVuelos fachada = new FachadaVuelosArreglos();

        // --- CREACIÓN DE CATÁLOGOS BÁSICOS ---
        Pais paisEc = new Pais("PA001", "Ecuador", "América");
        Pais paisUsa = new Pais("PA002", "Estados Unidos", "América");

        Ciudad quito = new Ciudad("CI001", "Quito", paisEc);
        Ciudad ny = new Ciudad("CI002", "New York", paisUsa);

        Aeropuerto uio = new Aeropuerto("AP001", "Mariscal Sucre", "UIO", quito);
        Aeropuerto jfk = new Aeropuerto("AP002", "John F. Kennedy", "JFK", ny);

        Aerolinea aerolinea1 = new Aerolinea("AL001", "Andes Air");

        // --- USUARIOS ---
        Pasaporte pas1 = new Pasaporte("PS001",
                new Fecha(1, 1, 2020),
                new Fecha(1, 1, 2030),
                "Ecuador");

        Usuario usuario1 = new Usuario("U001", "Juan Perez", "juan@example.com", "1234", pas1);

        try {
            fachada.agrega(usuario1);
            System.out.println("Se agregó el usuario Juan Pérez");
        } catch (FachadaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // --- VUELOS ---
        Vuelo vuelo1 = new Vuelo("AA101", aerolinea1, uio, jfk,
                new Fecha(10, 12, 2025),
                new Fecha(10, 12, 2025),
                500.0);

        vuelo1.agregarAsiento(new Asiento("1A", "Económica", true));
        vuelo1.agregarAsiento(new Asiento("1B", "Económica", true));
        vuelo1.agregarAsiento(new Asiento("1C", "Económica", false));

        try {
            fachada.agrega(vuelo1);
            System.out.println("Se agregó el vuelo AA101");
        } catch (FachadaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // --- RESERVA ---
        Asiento asientoLibre = vuelo1.obtenerAsientosDisponibles().get(0);
        Reserva reserva1 = new Reserva("R001", usuario1, vuelo1, asientoLibre,
                new Fecha(1, 11, 2025), "CREADA");

        try {
            fachada.agrega(reserva1);
            System.out.println("Se creó la reserva R001");
        } catch (FachadaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // --- CONSULTAS ---
        System.out.println("\n--- Lista de Vuelos ---");
        try {
            ArrayList<Vuelo> listaVuelos = fachada.consultarVuelos();
            System.out.println(listaVuelos);
        } catch (FachadaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n--- Reservas del usuario Juan Pérez ---");
        try {
            ArrayList<Reserva> reservasUsuario = fachada.consultarReservasUsuario(usuario1);
            System.out.println(reservasUsuario);
        } catch (FachadaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


