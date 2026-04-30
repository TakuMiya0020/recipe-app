package com.example01.recipe.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example01.recipe.entity.Recipe;
import com.example01.recipe.entity.RecipeIngredient;

public interface RecipeIngredientRepository extends JpaRepository<RecipeIngredient, Long> {
    List<RecipeIngredient> findByRecipe(Recipe recipe);
}