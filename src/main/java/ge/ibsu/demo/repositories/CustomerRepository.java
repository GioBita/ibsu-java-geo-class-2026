package ge.ibsu.demo.repositories;

import ge.ibsu.demo.dto.CustomerAddressView;
import ge.ibsu.demo.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("SELECT c.fullName AS fullName, a.city AS city, a.country AS country " +
           "FROM Customer c JOIN c.address a")
    List<CustomerAddressView> findAllCustomerAddressViews();
}
