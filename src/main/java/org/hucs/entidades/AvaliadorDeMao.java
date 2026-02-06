package org.hucs.entidades;

import java.util.*;
import java.util.stream.Collectors;

public class AvaliadorDeMao {

    public static MaoPoker avaliar(List<Carta> cartas) {

        cartas.sort(Comparator.comparingInt(c -> c.getValor().getForca()));

        boolean flush = isFlush(cartas);
        boolean straight = isStraight(cartas);

        Map<Valor, Long> contagem =
                cartas.stream()
                        .collect(Collectors.groupingBy(
                                Carta::getValor,
                                Collectors.counting()
                        ));

        if (straight && flush) {
            return new MaoPoker(ResultadoMao.STRAIGHT_FLUSH, maiorValor(cartas));
        }

        if (contagem.containsValue(4L)) {
            return new MaoPoker(ResultadoMao.QUADRA, valorComQuantidade(contagem, 4));
        }

        if (contagem.containsValue(3L) && contagem.containsValue(2L)) {
            return new MaoPoker(ResultadoMao.FULL_HOUSE, valorComQuantidade(contagem, 3));
        }

        if (flush) {
            return new MaoPoker(ResultadoMao.FLUSH, maiorValor(cartas));
        }

        if (straight) {
            return new MaoPoker(ResultadoMao.STRAIGHT, maiorValor(cartas));
        }

        if (contagem.containsValue(3L)) {
            return new MaoPoker(ResultadoMao.TRINCA, valorComQuantidade(contagem, 3));
        }

        long pares = contagem.values().stream().filter(v -> v == 2).count();

        if (pares == 2) {
            return new MaoPoker(ResultadoMao.DOIS_PARES, maiorPar(contagem));
        }

        if (pares == 1) {
            return new MaoPoker(ResultadoMao.UM_PAR, valorComQuantidade(contagem, 2));
        }

        return new MaoPoker(ResultadoMao.CARTA_ALTA, maiorValor(cartas));
    }

    private static boolean isFlush(List<Carta> cartas) {
        Naipe n = cartas.get(0).getNaipe();
        return cartas.stream().allMatch(c -> c.getNaipe() == n);
    }

    private static boolean isStraight(List<Carta> cartas) {
        for (int i = 0; i < cartas.size() - 1; i++) {
            int atual = cartas.get(i).getValor().getForca();
            int prox = cartas.get(i + 1).getValor().getForca();
            if (prox != atual + 1) return false;
        }
        return true;
    }

    private static int maiorValor(List<Carta> cartas) {
        return cartas.get(cartas.size() - 1).getValor().getForca();
    }

    private static int valorComQuantidade(Map<Valor, Long> map, int qtd) {
        return map.entrySet().stream()
                .filter(e -> e.getValue() == qtd)
                .map(e -> e.getKey().getForca())
                .findFirst()
                .orElse(0);
    }

    private static int maiorPar(Map<Valor, Long> map) {
        return map.entrySet().stream()
                .filter(e -> e.getValue() == 2)
                .map(e -> e.getKey().getForca())
                .max(Integer::compare)
                .orElse(0);
    }
}

