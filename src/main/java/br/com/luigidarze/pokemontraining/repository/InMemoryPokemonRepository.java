package br.com.luigidarze.pokemontraining.repository;

import br.com.luigidarze.pokemontraining.pokemon.Pokemon;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryPokemonRepository implements PokemonRepository {
    private final Map<Long, Pokemon> pokemonById;

    public InMemoryPokemonRepository() {
        pokemonById = new HashMap<>();
    }

    @Override
    public Pokemon save(Pokemon pokemon) {
        pokemonById.put(pokemon.getId(), pokemon);
        return pokemon;
    }

    @Override
    public boolean existsById(long id) {
        return pokemonById.containsKey(id);
    }

    @Override
    public Optional<Pokemon> findById(long id) {
        return Optional.ofNullable(pokemonById.get(id));
    }

    @Override
    public List<Pokemon> findAll() {
        List<Pokemon> pokemonList = new ArrayList<>();
        pokemonList.addAll(pokemonById.values());
        return pokemonList;
    }

}
