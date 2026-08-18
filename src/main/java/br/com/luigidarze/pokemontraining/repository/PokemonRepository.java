package br.com.luigidarze.pokemontraining.repository;

import br.com.luigidarze.pokemontraining.pokemon.Pokemon;
import java.util.List;
import java.util.Optional;

public interface PokemonRepository {
    Pokemon save(Pokemon pokemon);

    Optional<Pokemon> findById(long id);

    List<Pokemon> findAll();

    boolean existsById(long id);
}
