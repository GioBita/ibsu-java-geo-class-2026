package ge.ibsu.demo.dto;

public class OrderSummaryDto {

    private String customerName;
    private Double totalAmount;

    public OrderSummaryDto(String customerName, Double totalAmount) {
        this.customerName = customerName;
        this.totalAmount = totalAmount;
    }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
}
