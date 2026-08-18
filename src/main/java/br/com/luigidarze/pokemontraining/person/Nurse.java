package br.com.luigidarze.pokemontraining.person;

public class Nurse extends Person {
    public Nurse(long id, String name) {
        super(id, name);
    }

    @Override
    public String introduce() {
        return "Sou a enfermeira " + getName();
    }
}
