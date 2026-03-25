package com.pokecatcher.pokecatcher.models;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;




@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class pokemonModel {

    @NotNull(message = "Debe agregar un id")
    @Min(value = 1, message = "El id deber ser al menos 1")
    private int id;

    @NotBlank(message = "Debe dar al menos un nombre")
    private String name;

    @NotBlank(message = "Debe decir el tipo de pokemon")
    private String type;

    @NotNull(message = "El level es obligatorio")
    private int level;

    @NotBlank(message = "Debe colocar un genero")
    private String gender;

    @NotNull(message = "isShiny debe ser true or false")
    private boolean isShiny;

    @NotBlank(message = "la fecha no puede estar vacia")
    private String catchDate;


}
