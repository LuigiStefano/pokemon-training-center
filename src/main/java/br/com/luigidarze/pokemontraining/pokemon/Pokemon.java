package br.com.luigidarze.pokemontraining.pokemon;

import br.com.luigidarze.pokemontraining.exception.InvalidPokemonAttributeException;
import br.com.luigidarze.pokemontraining.exception.InvalidPokemonLevelException;

public class Pokemon {
    private final  long id;
    private String species;
    private String nickname;
    private int level;
    private int maxHp;
    private int currentHp;
    private int attack;
    private int defense;
    private final PokemonType type;


    public Pokemon(long id, String species, String nickname, int level, int maxHp, int attack, int defense, PokemonType type) {
        if (level < 1 || level > 100){
            throw new InvalidPokemonLevelException("Erro - Nível deve estar entre 1 e 100.");
        }
        validateAttributes(maxHp, attack, defense);
        this.id = id;
        this.species = species;
        this.nickname = nickname;
        this.level = level;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.attack = attack;
        this.defense = defense;
        this.type = type;
    }

    public long getId() {
        return id;
    }

    public String getSpecies() {
        return species;
    }

    public String getNickname() {
        return nickname;
    }

    public int getLevel() {
        return level;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public PokemonType getType() {
        return type;
    }

    public void setNickname(String nickname){
        this.nickname = nickname;
    }
    public boolean isFainted(){
        if (currentHp == 0){
            return true;
        }
        return false;
    }
    public PokemonStatus getStatus(){
        if (isFainted()){
            return PokemonStatus.FAINTED;
        }
        return PokemonStatus.HEALTHY;
    }
    public void takeDamage(int damage){
        if (currentHp < damage){
            currentHp = 0;
        }
        else {
            currentHp -= damage;
        }
    }
    public void heal(){
        currentHp = maxHp;
    }
    public String getDisplayName(){
        if (nickname != null && !nickname.isBlank()){
            return nickname;
        }
        return species;
    }
    private void validateAttributes(int maxHp, int attack, int defense){
        if (maxHp <= 0){
            throw new InvalidPokemonAttributeException("Erro - O HP máximo deve ser maior que 0.");
        }
        if (attack <= 0){
            throw new InvalidPokemonAttributeException("Erro - O Ataque deve ser maior que 0.");
        }
        if (defense <= 0){
            throw new InvalidPokemonAttributeException("Erro - A Defesa deve ser maior que 0.");
        }
    }

    public void evolveTo(String newSpecies){
        this.species = newSpecies;
    }
}
