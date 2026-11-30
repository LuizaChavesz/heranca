package main.model.personagem.concreto;

import main.model.personagem.Personagem;

public class Arqueiro extends Personagem {

    public Arqueiro(String nome) {
        super(nome);
    }

    @Override
    public void atacar() {
        System.out.println(this.nome + " dispara!");
    }

}
