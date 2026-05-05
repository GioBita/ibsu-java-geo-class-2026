package ge.ibsu.demo.controllers;

import ge.ibsu.demo.dto.CategoryStatsDto;
import ge.ibsu.demo.services.CategoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/stats")
    public List<CategoryStatsDto> getCategoryStats() {
        return categoryService.getCategoryStats();
    }
}
