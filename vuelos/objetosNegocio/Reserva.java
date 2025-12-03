package ec.edu.uce.vuelos.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

public class Reserva {

    private String idReserva;
    private Usuario usuario;
    private Vuelo vuelo;
    private Asiento asiento;
    private Fecha fechaReserva;
    private String estado; // Creada, Pagada, Cancelada

    public Reserva(String idReserva, Usuario usuario, Vuelo vuelo,
                   Asiento asiento, Fecha fechaReserva, String estado) {
        this.idReserva = idReserva;
        this.usuario = usuario;
        this.vuelo = vuelo;
        this.asiento = asiento;
        this.fechaReserva = fechaReserva;
        this.estado = estado;
    }

    public Reserva(String idReserva) {
        this(idReserva, null, null, null, null, null);
    }

    public String getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(String idReserva) {
        this.idReserva = idReserva;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Vuelo getVuelo() {
        return vuelo;
    }

    public void setVuelo(Vuelo vuelo) {
        this.vuelo = vuelo;
    }

    public Asiento getAsiento() {
        return asiento;
    }

    public void setAsiento(Asiento asiento) {
        this.asiento = asiento;
    }

    public Fecha getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(Fecha fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Reserva reserva = (Reserva) o;

        return idReserva != null ? idReserva.equals(reserva.idReserva) : reserva.idReserva == null;
    }

    @Override
    public int hashCode() {
        return idReserva != null ? idReserva.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Reserva " + idReserva + " [" + usuario + ", " + vuelo + ", asiento " + asiento + ", estado=" + estado + "]";
    }
}


