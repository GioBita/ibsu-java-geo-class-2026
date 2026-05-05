package ge.ibsu.demo.repositories;

import ge.ibsu.demo.dto.CategoryStatsDto;
import ge.ibsu.demo.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Query("SELECT new ge.ibsu.demo.dto.CategoryStatsDto(c.title, COUNT(p)) " +
           "FROM Product p JOIN p.category c " +
           "GROUP BY c.title " +
           "HAVING COUNT(p) > 3 " +
           "ORDER BY c.title ASC")
    List<CategoryStatsDto> findCategoryStats();
}
