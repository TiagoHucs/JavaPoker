package org.hucs.entidades;

import java.util.*;

public class Baralho {

    private final List<Carta> cartas = new ArrayList<>();

    public Baralho() {
        for (Naipe n : Naipe.values()) {
            for (Valor v : Valor.values()) {
                cartas.add(new Carta(v, n));
            }
        }
    }

    public void embaralhar() {
        Collections.shuffle(cartas);
    }

    public Carta comprar() {
        return cartas.remove(0);
    }
}

