package ec.edu.uce.vuelos.persistencia;

import ec.edu.uce.vuelos.objetosNegocio.Reserva;
import ec.edu.uce.vuelos.objetosNegocio.Usuario;

import java.util.ArrayList;

public class Reservas extends RepositorioBase<Reserva> {

    public Reservas() {
        super();
    }

    public ArrayList<Reserva> listaUsuario(Usuario usuario) {
        ArrayList<Reserva> lista = new ArrayList<>();
        for (Reserva reserva : datos) {
            if (reserva.getUsuario() != null && reserva.getUsuario().equals(usuario)) {
                lista.add(reserva);
            }
        }
        return lista;
    }
}


