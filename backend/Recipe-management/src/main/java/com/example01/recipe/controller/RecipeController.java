package com.example01.recipe.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example01.recipe.dto.RecipeRequest;
import com.example01.recipe.dto.RecipeResponse;
import com.example01.recipe.service.RecipeService;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    @Autowired
    private RecipeService service;

    @GetMapping
    public List<RecipeResponse> getAll() {
        return service.getAllRecipes();
    }

    @PostMapping
    public RecipeResponse create(@RequestBody RecipeRequest request) {
        return service.createRecipe(request);
    }
}
