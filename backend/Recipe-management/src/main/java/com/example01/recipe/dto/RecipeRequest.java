package com.example01.recipe.dto;

import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecipeRequest {

    private String name;
    private String description;
    private List<IngredientRequest> ingredients;

    // getter/setter
    @Getter
    @Setter
    public static class IngredientRequest {
        private String name;
        private Integer quantity;
        private String unit;

        // getter/setter
    }
}
