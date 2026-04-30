package com.example01.recipe.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example01.recipe.entity.Ingredient;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
    Optional<Ingredient> findByName(String name);
}