package es.ucm.camelup.view.dto;

import es.ucm.camelup.logic.gameObjects.enums.CamelColor;

public class BetDto {
    public CamelColor color;
    public Boolean forWin;

    public BetDto(CamelColor color, boolean forWin) {
        this.color = color;
        this.forWin = forWin;
    }

    public BetDto(){}
}
