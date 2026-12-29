package com.bookingtable.api.interfaces.customer;

import com.bookingtable.api.model.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ICustomerRepository extends JpaRepository<Customer, Long> {

}
