package br.com.luigidarze.pokemontraining.battle;

import br.com.luigidarze.pokemontraining.pokemon.Pokemon;

import java.util.Optional;

public class Battle {
    private final Pokemon attacker;
    private final Pokemon defender;

    public Battle(Pokemon attacker, Pokemon defender){
        this.attacker = attacker;
        this.defender = defender;
    }

    public int calculateDamage(){
        int damage = attacker.getAttack() - defender.getDefense();
        if (damage <=0){
            return 1;
        }
        return damage;
    }

    public void attack(){
        if (isFinished()){
            return;
        }
        int damage = calculateDamage();
        defender.takeDamage(damage);
    }

    public boolean isFinished(){
        return defender.isFainted();
    }

    public Optional<Pokemon> getWinner(){
        if (isFinished()){
            return Optional.of(attacker);
        }
        return Optional.empty();
    }
}
