package es.ucm.camelup.logic.events;

import es.ucm.camelup.logic.gameObjects.Camel;

public class CamelMovedEvent extends Event {
    // Camello movido y la altura nueva
    public Camel camel;
    public Integer height;

    public CamelMovedEvent(Camel camel, Integer height) {
        this.camel = camel;
        this.height = height;
    }
}
