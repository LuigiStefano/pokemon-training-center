package br.com.luigidarze.pokemontraining.person;

import br.com.luigidarze.pokemontraining.pokemon.Pokemon;

public class Nurse extends Person {
    public Nurse(long id, String name) {
        super(id, name);
    }

    @Override
    public String introduce() {
        return "Sou a enfermeira " + getName();
    }

    public void healPokemon(Pokemon pokemon){
        pokemon.heal();
    }
}
