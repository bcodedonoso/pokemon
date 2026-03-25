package com.pokecatcher.pokecatcher.repositories;

import com.pokecatcher.pokecatcher.models.pokemonModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository

public class pokemonRepository {

    private List<pokemonModel> pokemonList = new ArrayList<>();


    public pokemonRepository(){
        pokemonList.add(new pokemonModel(1,"pikachu","electrico",1, "fluido", true, "25-03-2026")
        );
    }

    public List<pokemonModel> showPokemonList() {
        return pokemonList;
    }
}
