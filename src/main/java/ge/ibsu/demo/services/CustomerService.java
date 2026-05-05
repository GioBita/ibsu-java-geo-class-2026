package ge.ibsu.demo.services;

import ge.ibsu.demo.dto.CustomerAddressView;
import ge.ibsu.demo.repositories.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<CustomerAddressView> getCustomerAddressViews() {
        return customerRepository.findAllCustomerAddressViews();
    }
}
