package ge.ibsu.demo.controllers;

import ge.ibsu.demo.dto.CustomerAddressView;
import ge.ibsu.demo.services.CustomerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/address-view")
    public List<CustomerAddressView> getCustomerAddressViews() {
        return customerService.getCustomerAddressViews();
    }
}
