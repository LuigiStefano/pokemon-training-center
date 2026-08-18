package br.com.luigidarze.pokemontraining.center;

import br.com.luigidarze.pokemontraining.person.Nurse;
import br.com.luigidarze.pokemontraining.pokemon.Pokemon;
import br.com.luigidarze.pokemontraining.team.Team;

public class PokemonCenter {
    private final Nurse nurse;

    public PokemonCenter(Nurse nurse){
        this.nurse = nurse;
    }

    public void healTeam(Team team){
        team.getMembers().forEach(pokemon -> nurse.healPokemon(pokemon));
    }
}
