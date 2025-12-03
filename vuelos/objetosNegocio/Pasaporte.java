package ec.edu.uce.vuelos.objetosNegocio;

import ec.edu.uce.objetosServicio.Fecha;

/**
 * Clase simple de dominio para modelar el Pasaporte del pasajero.
 */
public class Pasaporte {

    private String idPasaporte;
    private Fecha fechaEmision;
    private Fecha fechaVencimiento;
    private String paisEmision;

    public Pasaporte(String idPasaporte, Fecha fechaEmision, Fecha fechaVencimiento, String paisEmision) {
        this.idPasaporte = idPasaporte;
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
        this.paisEmision = paisEmision;
    }

    public Pasaporte(String idPasaporte) {
        this(idPasaporte, null, null, null);
    }

    public String getIdPasaporte() {
        return idPasaporte;
    }

    public void setIdPasaporte(String idPasaporte) {
        this.idPasaporte = idPasaporte;
    }

    public Fecha getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Fecha fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Fecha getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Fecha fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getPaisEmision() {
        return paisEmision;
    }

    public void setPaisEmision(String paisEmision) {
        this.paisEmision = paisEmision;
    }

    public boolean verificarVigencia() {
        // Regresa true si la fecha actual es anterior a la fecha de vencimiento.
        // Para mantener el proyecto simple, delegamos la comparación a Fecha.compareTo().
        if (fechaVencimiento == null) return false;
        return Fecha.hoy().compareTo(fechaVencimiento) <= 0;
    }

    @Override
    public String toString() {
        return idPasaporte + ", " + paisEmision + ", vence: " + fechaVencimiento;
    }
}


