package br.com.luigidarze.pokemontraining.person;

public class Trainer extends Person{
    public Trainer(long id, String name){
        super(id, name);
    }


    @Override
    public String introduce(){
        return "Treinador: " + getName();
    }
}
