package main;

import main.model.personagem.concreto.Guerreira;

public class Main {
    public static void main(String[] args) {
        Guerreira g = new Guerreira ("Enola");
        g.receberDano(20);
        if (g.defender()) {
            System.out.println("Defendendo... :-)");
        } else {
            System.out.println("Desprotegido... :-(");
        }
        System.out.println(g.getNome() + " tem " + g.getVida() + " pontos vida.");
    }
}
