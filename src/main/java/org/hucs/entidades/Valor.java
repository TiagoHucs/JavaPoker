package org.hucs.entidades;

public enum Valor {
    DOIS("2", 2), TRES("3", 3), QUATRO("4", 4),
    CINCO("5", 5), SEIS("6", 6), SETE("7", 7),
    OITO("8", 8), NOVE("9", 9), DEZ("10", 10),
    VALETE("J", 11), DAMA("Q", 12), REI("K", 13),
    AS("A", 14);

    private final String simbolo;
    private final int forca;

    Valor(String simbolo, int forca) {
        this.simbolo = simbolo;
        this.forca = forca;
    }

    public int getForca() {
        return forca;
    }

    public String getSimbolo() {
        return simbolo;
    }

}

