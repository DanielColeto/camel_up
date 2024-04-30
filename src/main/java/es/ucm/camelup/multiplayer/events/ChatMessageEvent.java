package es.ucm.camelup.multiplayer.events;

import es.ucm.camelup.logic.events.Event;
// evento para indicar un mensaje nuevo en el chat
public class ChatMessageEvent extends Event {
    public String playerAlias;
    public String msg;

    public ChatMessageEvent(String playerAlias, String msg) {
        this.playerAlias = playerAlias;
        this.msg = msg;
    }
}
