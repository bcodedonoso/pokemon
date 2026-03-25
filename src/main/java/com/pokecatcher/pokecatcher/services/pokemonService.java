package com.pokecatcher.pokecatcher.services;

import com.pokecatcher.pokecatcher.models.pokemonModel;
import com.pokecatcher.pokecatcher.repositories.pokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class pokemonService {
    @Autowired

    private pokemonRepository pokemonRepository;


    public List<pokemonModel> listPokemon(){
        return pokemonRepository.showPokemonList();
    }
}
