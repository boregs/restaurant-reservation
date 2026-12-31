package com.bookingtable.api.interfaces.customer;

import com.bookingtable.api.dto.customer.CustomerGetResponse;
import com.bookingtable.api.model.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface ICustomerRepository extends JpaRepository<Customer, Long> {
    Customer findByUuid(UUID uuid);

    long deleteByUuid(UUID uuid);
}
