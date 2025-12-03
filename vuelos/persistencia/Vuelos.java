package ec.edu.uce.vuelos.persistencia;

import ec.edu.uce.vuelos.objetosNegocio.Aerolinea;
import ec.edu.uce.vuelos.objetosNegocio.Aeropuerto;
import ec.edu.uce.vuelos.objetosNegocio.Vuelo;

import java.util.ArrayList;

public class Vuelos extends RepositorioBase<Vuelo> {

    public Vuelos() {
        super();
    }

    public ArrayList<Vuelo> listaAerolinea(Aerolinea aerolinea) {
        ArrayList<Vuelo> lista = new ArrayList<>();
        for (Vuelo vuelo : datos) {
            if (vuelo.getAerolinea() != null && vuelo.getAerolinea().equals(aerolinea)) {
                lista.add(vuelo);
            }
        }
        return lista;
    }

    public ArrayList<Vuelo> listaOrigenDestino(Aeropuerto origen, Aeropuerto destino) {
        ArrayList<Vuelo> lista = new ArrayList<>();
        for (Vuelo vuelo : datos) {
            if (vuelo.getOrigen() != null && vuelo.getDestino() != null &&
                    vuelo.getOrigen().equals(origen) && vuelo.getDestino().equals(destino)) {
                lista.add(vuelo);
            }
        }
        return lista;
    }

    public ArrayList<Vuelo> listaAeropuerto(Aeropuerto aeropuerto) {
        ArrayList<Vuelo> lista = new ArrayList<>();
        for (Vuelo vuelo : datos) {
            if (vuelo.getOrigen() != null && vuelo.getOrigen().equals(aeropuerto) ||
                    vuelo.getDestino() != null && vuelo.getDestino().equals(aeropuerto)) {
                lista.add(vuelo);
            }
        }
        return lista;
    }
}


