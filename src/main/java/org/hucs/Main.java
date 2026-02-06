package org.hucs;

import org.hucs.entidades.AvaliadorDeMao;
import org.hucs.entidades.Baralho;
import org.hucs.entidades.Jogador;
import org.hucs.entidades.MaoPoker;

public class Main {

    public static void main(String[] args) {
        Baralho baralho = new Baralho();
        baralho.embaralhar();

        Jogador jogador = new Jogador("Você");
        Jogador bot = new Jogador("Bot");

        // 5 cartas estilo poker clássico
        for (int i = 0; i < 5; i++) {
            jogador.receberCarta(baralho.comprar());
            bot.receberCarta(baralho.comprar());
        }

        jogador.mostrarCartas();
        System.out.println();
        bot.mostrarCartas();

        MaoPoker maoJogador = AvaliadorDeMao.avaliar(jogador.getCartas());
        MaoPoker maoBot = AvaliadorDeMao.avaliar(bot.getCartas());

        System.out.println("\nResultado:");
        System.out.println(jogador.getNome() + " -> " + maoJogador);
        System.out.println(bot.getNome() + " -> " + maoBot);

        if (maoJogador.getTipo().ordinal() > maoBot.getTipo().ordinal()) {
            System.out.println("\nVocê venceu!");
        } else if (maoJogador.getTipo().ordinal() < maoBot.getTipo().ordinal()) {
            System.out.println("\nBot venceu!");
        } else {
            System.out.println("\nEmpate técnico!");
        }

    }
}
