package br.com.luigidarze.pokemontraining.console;

import br.com.luigidarze.pokemontraining.exception.InvalidPokemonAttributeException;
import br.com.luigidarze.pokemontraining.exception.InvalidPokemonLevelException;
import br.com.luigidarze.pokemontraining.pokemon.Pokemon;
import br.com.luigidarze.pokemontraining.pokemon.PokemonType;
import br.com.luigidarze.pokemontraining.repository.PokemonRepository;

import java.util.ArrayList;
import java.util.List;

public class ConsoleMenu {
    private final InputReader inputReader;
    private final PokemonRepository pokemonRepository;

    public ConsoleMenu(InputReader inputReader, PokemonRepository pokemonRepository) {
        this.inputReader = inputReader;
        this.pokemonRepository = pokemonRepository;
    }

    public void start() {
        int option;
        do {
            System.out.println("--------Menu---------");
            System.out.println("0 - Encerrar Sistema");
            System.out.println("1 - Cadastrar Pokemon");
            System.out.println("2 - Listar Pokemon");
            option = inputReader.readInt("Escolha uma opção");
            switch (option) {
                case 1:
                    registerPokemon();
                    break;
                case 2:
                    listPokemon();
                    break;
                case 0:
                    System.out.println("Encerrando o Sistema.");
                    break;
                default:
                    System.out.println("Opção invalida. Retornando ao Menu");

            }
        } while (option != 0);
    }

    private void registerPokemon() {
        long id = inputReader.readLong("id");
        if (pokemonRepository.existsById(id)){
            System.out.println("Erro - Já existe um Pokémon com esse ID.");
            return;
        }
        String species = inputReader.readString("especie");
        String nickname = inputReader.readOptionalString("apelido");
        int level = inputReader.readIntInRange("nível", 1, 100);
        int maxHp = inputReader.readPositiveInt("vida");
        int attack = inputReader.readPositiveInt("ataque");
        int defense = inputReader.readPositiveInt("defesa");
        PokemonType[] pokemonTypes = PokemonType.values();

        int typeOption;
        for (int i = 0; i < pokemonTypes.length; i++) {
            System.out.println((i + 1) + ". " + pokemonTypes[i]);
        }
        typeOption = inputReader.readIntInRange("Digite o numero correspondente ao tipo", 1, pokemonTypes.length);


        PokemonType pokemonType = pokemonTypes[typeOption - 1];
        try {
            Pokemon pokemon = new Pokemon(id, species, nickname, level, maxHp, attack, defense, pokemonType);
            pokemonRepository.save(pokemon);
            System.out.println("Pokémon cadastrado: " + pokemon.getDisplayName());
        } catch (InvalidPokemonLevelException | InvalidPokemonAttributeException e) {
            System.out.println(e.getMessage());
        }

    }

    private void listPokemon() {
        List<Pokemon> pokemonList = pokemonRepository.findAll();
        if (pokemonList.isEmpty()) {
            System.out.println("Não existem pokemons cadastrados.");
        } else {
            for (Pokemon p : pokemonList) {
                System.out.println("ID: " + p.getId());
                System.out.println("Nome: " + p.getDisplayName());
                System.out.println("Nível: " + p.getLevel());
                System.out.println("Tipo: " + p.getType());
                System.out.println("Status: " + p.getStatus());
                System.out.println();
            }
        }

    }
}
