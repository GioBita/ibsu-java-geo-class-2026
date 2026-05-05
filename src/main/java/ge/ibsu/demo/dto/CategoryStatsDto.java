package ge.ibsu.demo.dto;

public class CategoryStatsDto {

    private String categoryTitle;
    private Long productCount;

    public CategoryStatsDto(String categoryTitle, Long productCount) {
        this.categoryTitle = categoryTitle;
        this.productCount = productCount;
    }

    public String getCategoryTitle() { return categoryTitle; }
    public void setCategoryTitle(String categoryTitle) { this.categoryTitle = categoryTitle; }

    public Long getProductCount() { return productCount; }
    public void setProductCount(Long productCount) { this.productCount = productCount; }
}
