package com.pokecatcher.pokecatcher.controllers;

import com.pokecatcher.pokecatcher.models.pokemonModel;
import com.pokecatcher.pokecatcher.services.pokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pokemons")

public class pokemonController {

    @Autowired
    private pokemonService pokemonService;

    @GetMapping()
    public List<pokemonModel> {return shoPokemonModels pokemonService.listPokemon()}


}
