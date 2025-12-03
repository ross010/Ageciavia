package ec.edu.uce.vuelos.persistencia;

import ec.edu.uce.excepciones.PersistenciaException;

import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio genérico muy sencillo basado en ArrayList,
 * equivalente al papel que juega {@code Medios} / {@code Generos}
 * en el proyecto "Amante de la Música".
 */
public class RepositorioBase<T> {

    protected List<T> datos;

    public RepositorioBase() {
        this.datos = new ArrayList<>();
    }

    protected int indice(T objeto) {
        return datos.indexOf(objeto);
    }

    public T obten(T objeto) {
        int pos = indice(objeto);
        if (pos >= 0) return datos.get(pos);
        return null;
    }

    public void agrega(T objeto) throws PersistenciaException {
        datos.add(objeto);
    }

    public void actualiza(T objeto) throws PersistenciaException {
        int pos = indice(objeto);
        if (pos < 0) {
            throw new PersistenciaException("Objeto inexistente");
        }
        datos.set(pos, objeto);
    }

    public void elimina(T objeto) throws PersistenciaException {
        int pos = indice(objeto);
        if (pos < 0) {
            throw new PersistenciaException("Objeto inexistente");
        }
        datos.remove(pos);
    }

    public ArrayList<T> lista() {
        return new ArrayList<>(datos);
    }
}


