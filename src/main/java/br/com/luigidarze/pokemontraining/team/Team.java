package br.com.luigidarze.pokemontraining.team;

import br.com.luigidarze.pokemontraining.exception.TeamFullException;
import br.com.luigidarze.pokemontraining.person.Trainer;
import br.com.luigidarze.pokemontraining.pokemon.Pokemon;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private final Trainer trainer;
    private final List<Pokemon> members;

    public Team(Trainer trainer){
        this.trainer = trainer;
        this.members = new ArrayList<>();
    }

    public void addPokemon(Pokemon pokemon){
        if (isFull()){
            throw new TeamFullException("Erro - O time está com os 6 espaços ocupados");
        }
        members.add(pokemon);
    }

    public List<Pokemon> getMembers() {
        return List.copyOf(members);
    }

    public Trainer getTrainer(){
        return trainer;
    }

    public boolean isFull(){
        return members.size() >= 6;
    }
}
