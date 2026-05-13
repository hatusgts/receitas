package hatus.senai.receita.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hatus.senai.receita.entity.Categoria;
import hatus.senai.receita.entity.Recipe;
import hatus.senai.receita.repository.RecipeRepository;

@Service
public class RecipeService {
    
    @Autowired
    private RecipeRepository recipeRepository;

    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    public Recipe getRecipeById(Long id) {
        return recipeRepository.findById(id).orElse(null);
    }

    public List<Recipe> getRecipesByName(String nome) {
        return recipeRepository.findBynome(nome);
    }

    public Recipe saveRecipe(Recipe recipe) {
        if (recipe.getNome() == null || recipe.getNome().length() < 3) {
            throw new IllegalArgumentException("Nome deve ter no mínimo 3 caracteres");
        }
        
        if (recipe.getModoPreparo() == null || recipe.getModoPreparo().length() < 10) {
            throw new IllegalArgumentException("Modo de preparo deve ter no mínimo 10 caracteres");
        }
        
        if (recipe.getIngredientes() == null || recipe.getIngredientes().isEmpty()) {
            throw new IllegalArgumentException("Ingredientes não podem estar vazios");
        }
        
        if (recipe.getTempoPreparo() == null || recipe.getTempoPreparo() < 1) {
            throw new IllegalArgumentException("Tempo de preparo deve ser maior que 0");
        }
        
        if (recipe.getPorcoes() == null || recipe.getPorcoes() < 1) {
            throw new IllegalArgumentException("Porções deve ser maior que 0");
        }
        
        if (recipe.getDataCadastro() == null) {
            recipe.setDataCadastro(LocalDateTime.now());
        }
        return recipeRepository.save(recipe);
    }

    public void deleteRecipe(Long id) {
        recipeRepository.deleteById(id);
    }

}
