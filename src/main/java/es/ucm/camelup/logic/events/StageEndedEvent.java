package es.ucm.camelup.logic.events;

public class StageEndedEvent extends Event {
    public Integer stage;

    public StageEndedEvent(Integer stage) {
        this.stage = stage;
    }
}
