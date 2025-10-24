package br.padroes.strategy.app;

import br.padroes.strategy.model.Disciplina;
import br.padroes.strategy.strategy.Geometrica;
import br.padroes.strategy.strategy.Aritmetica;
import br.padroes.strategy.strategy.MediaStrategy;


public class Main {
    public static void main(String[] args) {
        MediaStrategy estrategia = new Aritmetica();
        MediaStrategy estrategia2 = new Geometrica();
        Disciplina d = new Disciplina(estrategia);
        Disciplina d2 = new Disciplina(estrategia2);

        d.setNome("Padrões de Desenvolvimento");
        d.setP1(10);
        d.setP2(5);
        d.calcularMedia();

        System.out.println("=== MÉDIA ARITMÉTICA ===");
        System.out.printf("P1: %.2f  P2: %.2f  Média: %.2f  Situação: %s%n",
                d.getP1(), d.getP2(), d.getMedia(), d.getSituacao());
        System.out.println("\n");

        d2.setNome("Padrões de Desenvolvimento");
        d2.setP1(10);
        d2.setP2(5);
        d2.calcularMedia();

        System.out.println("=== MÉDIA GEOMÉTRICA ===");
        System.out.printf("P1: %.2f  P2: %.2f  Média: %.2f  Situação: %s%n",
                d2.getP1(), d2.getP2(), d2.getMedia(), d2.getSituacao());
    }
}