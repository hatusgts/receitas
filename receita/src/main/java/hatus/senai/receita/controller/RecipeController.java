package hatus.senai.receita.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import hatus.senai.receita.entity.Categoria;
import hatus.senai.receita.entity.Recipe;
import hatus.senai.receita.service.RecipeService;

@RequestMapping("/receitas")
@RestController
public class RecipeController {
    
    @Autowired
    private RecipeService recipeService;

    @GetMapping("/listar")
    public List<Recipe> getRecipes() {
        return recipeService.getAllRecipes();
    }

    @GetMapping("/buscar")
    public List<Recipe> getRecipesByName(@RequestParam String nome) {
        return recipeService.getRecipesByName(nome);
    }

    @GetMapping("/buscar/{id}")
    public Recipe getRecipeById(@PathVariable Long id) {
        return recipeService.getRecipeById(id);
    }

    @PostMapping("/salvar")
    public Recipe saveRecipe(@RequestBody Recipe recipe) {
        return recipeService.saveRecipe(recipe);
    }

    @DeleteMapping("/deletar/{id}")
    public void deleteRecipe(@PathVariable Long id) {
        recipeService.deleteRecipe(id);
    }

}
