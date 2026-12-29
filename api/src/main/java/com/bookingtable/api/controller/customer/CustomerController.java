package com.bookingtable.api.controller.customer;

import com.bookingtable.api.dto.customer.CustomerCreateRequest;
import com.bookingtable.api.dto.customer.CustomerGetRequest;
import com.bookingtable.api.dto.customer.CustomerGetResponse;
import com.bookingtable.api.service.customer.CustomerService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {
    private final CustomerService customerService;
    private static final Logger log = LoggerFactory.getLogger(CustomerService.class);

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // TODO: figure out how to return the customer entity and validate the recieved UUID
    @GetMapping("/me")
    public ResponseEntity<Void> returnMyUser(@AuthenticationPrincipal Jwt jwtToken){
        CustomerGetResponse response = customerService.getUser(jwtToken.getSubject());

        return ResponseEntity.status(HttpStatus.OK).build();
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
