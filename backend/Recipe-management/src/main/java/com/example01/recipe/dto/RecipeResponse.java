package com.example01.recipe.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecipeResponse {

    private Long id;
    private String name;
    private String description;
    private List<IngredientResponse> ingredients;

    @Getter
    @Setter
    public static class IngredientResponse {
        private String name;
        private Integer quantity;
        private String unit;
    }
}