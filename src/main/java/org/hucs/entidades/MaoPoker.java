package org.hucs.entidades;

public class MaoPoker {

    private final ResultadoMao tipo;
    private final int forca;

    public MaoPoker(ResultadoMao tipo, int forca) {
        this.tipo = tipo;
        this.forca = forca;
    }

    public ResultadoMao getTipo() {
        return tipo;
    }

    public int getForca() {
        return forca;
    }

    @Override
    public String toString() {
        return tipo + " (força " + forca + ")";
    }
}

