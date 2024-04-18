package es.ucm.camelup.logic.snapshot;

public interface Snapshotable<T> {
    T getSnapshot(); // guarda

    void setFromSnapshot(T snapshot); // carga
}
