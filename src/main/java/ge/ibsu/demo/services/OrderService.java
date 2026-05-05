package ge.ibsu.demo.services;

import ge.ibsu.demo.dto.OrderSummaryDto;
import ge.ibsu.demo.dto.Paging;
import ge.ibsu.demo.repositories.OrderRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Page<OrderSummaryDto> getOrderSummaries(Paging paging) {
        Pageable pageable = PageRequest.of(paging.getPage() - 1, paging.getSize());
        LocalDate cutoffDate = LocalDate.of(2025, 1, 1);
        return orderRepository.findOrderSummariesAfterDate(cutoffDate, pageable);
    }
}
