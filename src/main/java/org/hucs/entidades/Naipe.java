package org.hucs.entidades;

public enum Naipe {
    COPAS("♥"), OUROS("♦"), PAUS("♣"), ESPADAS("♠");

    private final String simbolo;

    Naipe(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getSimbolo() {
        return this.simbolo;
    }
}
