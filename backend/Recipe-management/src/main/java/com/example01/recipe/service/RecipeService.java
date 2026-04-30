package com.example01.recipe.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example01.recipe.entity.*;
import com.example01.recipe.repository.*;
import com.example01.recipe.dto.*;

import java.util.List;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private IngredientRepository ingredientRepository;

    @Autowired
    private RecipeIngredientRepository recipeIngredientRepository;

    // ★ POST用（ここを修正）
    public RecipeResponse createRecipe(RecipeRequest request) {

        // ① Recipe保存
        Recipe recipe = new Recipe();
        recipe.setName(request.getName());
        recipe.setDescription(request.getDescription());
        recipeRepository.save(recipe);

        // ② 材料ループ
        for (RecipeRequest.IngredientRequest ir : request.getIngredients()) {

            Ingredient ingredient = ingredientRepository
                    .findByName(ir.getName())
                    .orElseGet(() -> {
                        Ingredient i = new Ingredient();
                        i.setName(ir.getName());
                        return ingredientRepository.save(i);
                    });

            RecipeIngredient ri = new RecipeIngredient();
            ri.setRecipe(recipe);
            ri.setIngredient(ingredient);
            ri.setQuantity(ir.getQuantity());
            ri.setUnit(ir.getUnit());

            recipeIngredientRepository.save(ri);
        }

        // 🔥 ここが重要（NULL対策）
        return convertToResponse(recipe);
    }

    public List<RecipeResponse> getAllRecipes() {

        List<Recipe> recipes = recipeRepository.findAll();

        return recipes.stream()
                .map(this::convertToResponse)
                .toList();
    }

    // DTO変換
    private RecipeResponse convertToResponse(Recipe recipe) {

        RecipeResponse res = new RecipeResponse();
        res.setId(recipe.getId());
        res.setName(recipe.getName());
        res.setDescription(recipe.getDescription());

        List<RecipeResponse.IngredientResponse> list =
                recipeIngredientRepository.findByRecipe(recipe).stream()
                .map(ri -> {
                    RecipeResponse.IngredientResponse ir =
                            new RecipeResponse.IngredientResponse();
                    ir.setName(ri.getIngredient().getName());
                    ir.setQuantity(ri.getQuantity());
                    ir.setUnit(ri.getUnit());
                    return ir;
                }).toList();

        res.setIngredients(list);

        return res;
    }
}