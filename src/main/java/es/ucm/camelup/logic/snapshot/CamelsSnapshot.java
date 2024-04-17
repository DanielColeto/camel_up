package es.ucm.camelup.logic.snapshot;

import es.ucm.camelup.logic.gameObjects.structures.CamelStack;

import java.util.SortedMap;

public class CamelsSnapshot {
    // guarda los camellos
    public int camelsCount;
    public int numUnmovedCamels;
    //public Random random; fixme guardar la semilla
    public SortedMap<Integer, CamelStack> camels; // ordenado por posición
}
