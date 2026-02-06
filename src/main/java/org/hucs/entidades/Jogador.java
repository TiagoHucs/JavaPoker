package org.hucs.entidades;

import java.util.*;

public class Jogador {
    private final String nome;
    private final List<Carta> cartas = new ArrayList<>();

    public Jogador(String nome) {
        this.nome = nome;
    }

    public void receberCarta(Carta carta) {
        cartas.add(carta);
    }

    public List<Carta> getCartas() {
        return cartas;
    }

    public String getNome() {
        return nome;
    }

    public void mostrarCartas() {
        System.out.print(nome + ":");
        cartas.forEach(c -> System.out.print(" " + c.getSimbolo() + " "));
    }
}
