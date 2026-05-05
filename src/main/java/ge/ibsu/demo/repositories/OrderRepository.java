package ge.ibsu.demo.repositories;

import ge.ibsu.demo.dto.OrderSummaryDto;
import ge.ibsu.demo.entities.OrderEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

    @Query(value = "SELECT new ge.ibsu.demo.dto.OrderSummaryDto(o.customerName, o.totalAmount) " +
                   "FROM OrderEntity o " +
                   "WHERE o.orderDate > :cutoffDate",
           countQuery = "SELECT COUNT(o) FROM OrderEntity o WHERE o.orderDate > :cutoffDate")
    Page<OrderSummaryDto> findOrderSummariesAfterDate(@Param("cutoffDate") LocalDate cutoffDate, Pageable pageable);
}
