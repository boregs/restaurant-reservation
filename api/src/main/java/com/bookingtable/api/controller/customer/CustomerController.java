package com.bookingtable.api.controller.customer;

import com.bookingtable.api.dto.customer.CustomerRequest;
import com.bookingtable.api.service.customer.CustomerService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {
    private final CustomerService customerService;
    private static final Logger log = LoggerFactory.getLogger(CustomerService.class);

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> createNewUser(@Valid @RequestBody CustomerCreateRequest request){
        try {
            customerService.RegisterCustomer(request);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (Exception e){
            log.error("Failed to register customer", e);
            return ResponseEntity.badRequest().build();
        }
    }
}
