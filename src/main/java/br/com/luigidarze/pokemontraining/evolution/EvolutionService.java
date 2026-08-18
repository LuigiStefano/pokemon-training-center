package br.com.luigidarze.pokemontraining.evolution;

import br.com.luigidarze.pokemontraining.pokemon.Pokemon;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class EvolutionService {
    private final Map<String, String> evolutions;

    public EvolutionService() {
        evolutions = new HashMap<>();
        evolutions.put("Squirtle", "Wartortle");
        evolutions.put("Wartortle", "Blastoise");
    }

    public Optional<String> findEvolution(String species){
        return Optional.ofNullable(evolutions.get(species));
    }
    public boolean canEvolve(String species){
        return findEvolution(species).isPresent();
    }

    public boolean evolve(Pokemon pokemon){
        Optional<String> evolution = findEvolution(pokemon.getSpecies());
        if (evolution.isPresent()){
            pokemon.evolveTo(evolution.get());
            return true;
        }
        return false;
    }
}
