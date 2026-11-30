package main;

import main.model.personagem.Personagem;
import main.model.personagem.concreto.Arqueiro;
import main.model.personagem.concreto.Curandeira;
import main.model.personagem.concreto.Guerreira;
import main.model.personagem.concreto.Mago;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Guerreira g = new Guerreira ("Enola");
        ArrayList <Personagem> equipe = new ArrayList();
        equipe.add(new Arqueiro("Robin"));
        equipe.add (new Curandeira("Melin"));
        equipe.add (new Mago("Katniss"));

        for (Personagem p : equipe) {
            p.atacar();
        }
        g.receberDano(20);
        if (g.defender()) {
            System.out.println("Defendendo... :-)");
        } else {
            System.out.println("Desprotegido... :-(");
        }
        System.out.println(g.getNome() + " tem " + g.getVida() + " pontos vida.");
    }
}

// Personagem p = new Curandeira("Ana"); - compila pois Curandeira é uma classe filha de Personagem, e toda classe filha é atribuída à mãe.
//
//
//Curandeira c = new Personagem("Ana"); - não compila pois Personagem é a classe mãe e Curandeira é a classe filha, e uma classe mãe não pode ser atribuída a uma classe filha.