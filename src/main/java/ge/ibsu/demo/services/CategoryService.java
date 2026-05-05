package ge.ibsu.demo.services;

import ge.ibsu.demo.dto.CategoryStatsDto;
import ge.ibsu.demo.repositories.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryStatsDto> getCategoryStats() {
        return categoryRepository.findCategoryStats();
    }
}
