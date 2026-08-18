package br.com.luigidarze.pokemontraining.application;

import br.com.luigidarze.pokemontraining.console.ConsoleMenu;
import br.com.luigidarze.pokemontraining.console.InputReader;
import br.com.luigidarze.pokemontraining.repository.InMemoryPokemonRepository;
import br.com.luigidarze.pokemontraining.repository.PokemonRepository;

public class Application {
    public static void main(String[] args){
        InputReader inputReader = new InputReader();
        PokemonRepository pokemonRepository = new InMemoryPokemonRepository();
        ConsoleMenu consoleMenu = new ConsoleMenu(inputReader, pokemonRepository);
        consoleMenu.start();
    }
}
