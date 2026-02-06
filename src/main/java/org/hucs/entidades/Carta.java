package org.hucs.entidades;

public class Carta {
    private final Valor valor;
    private final Naipe naipe;

    public Carta(Valor valor, Naipe naipe) {
        this.valor = valor;
        this.naipe = naipe;
    }

    public Valor getValor() {
        return valor;
    }

    public Naipe getNaipe() {
        return naipe;
    }

    @Override
    public String toString() {
        return valor + " de " + naipe;
    }

    public void print(){
     System.out.print(this.valor.getSimbolo() + this.naipe.getSimbolo());
    }

    public String getSimbolo() {
        return this.valor.getSimbolo() + this.naipe.getSimbolo();
    }
}

