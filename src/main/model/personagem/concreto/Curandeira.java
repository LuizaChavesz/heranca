package main.model.personagem.concreto;

import main.model.personagem.Personagem;

public class Curandeira extends Personagem {

    public Curandeira(String nome) {
        super(nome);
    }
    @Override
    public void atacar() {
        super.atacar();
        System.out.println("...e cura!");
    }
}
