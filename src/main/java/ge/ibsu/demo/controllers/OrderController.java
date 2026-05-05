package ge.ibsu.demo.controllers;

import ge.ibsu.demo.dto.OrderSummaryDto;
import ge.ibsu.demo.dto.Paging;
import ge.ibsu.demo.dto.RequestData;
import ge.ibsu.demo.services.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/summaries")
    public Page<OrderSummaryDto> getOrderSummaries(@RequestBody RequestData<Object> rd) {
        return orderService.getOrderSummaries(rd.getPaging());
    }
}
