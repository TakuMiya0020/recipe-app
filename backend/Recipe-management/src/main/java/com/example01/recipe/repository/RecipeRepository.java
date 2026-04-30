package com.example01.recipe.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example01.recipe.entity.Recipe;
import java.util.List;

import org.springframework.data.jpa.repository.Query;




public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    // 一覧（材料も一緒に取得）
    @Query("""
    SELECT DISTINCT r FROM Recipe r
    LEFT JOIN FETCH r.recipeIngredients ri
    LEFT JOIN FETCH ri.ingredient
    """)
    List<Recipe> findAllWithIngredients();
}