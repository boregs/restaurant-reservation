package com.bookingtable.api.controller.customer;

import com.bookingtable.api.dto.customer.CustomerCreateRequest;
import com.bookingtable.api.dto.customer.CustomerGetRequest;
import com.bookingtable.api.dto.customer.CustomerGetResponse;
import com.bookingtable.api.dto.customer.CustomerUpdateRequest;
import com.bookingtable.api.exception.EmailAlreadyUsedException;
import com.bookingtable.api.exception.FailedUpdateException;
import com.bookingtable.api.exception.MissingObjectIdentifierException;
import com.bookingtable.api.exception.NotFoundException;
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

    @GetMapping("/me")
    public ResponseEntity<CustomerGetResponse> returnMyUser(@AuthenticationPrincipal Jwt jwtToken){
        CustomerGetResponse response = customerService.getUser(jwtToken.getSubject());

        return response == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<Void> createNewUser(@Valid @RequestBody CustomerCreateRequest request){
        try {
            customerService.registerNewUser(request);

            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch(EmailAlreadyUsedException ex){
            return ResponseEntity.badRequest().build();
        }
        catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/me")
    public ResponseEntity<CustomerUpdateRequest> updateUser(@AuthenticationPrincipal Jwt jwtToken, @Valid @RequestBody CustomerUpdateRequest request){
        try{
            customerService.updateUser(jwtToken.getSubject(), request);
            return ResponseEntity.status(HttpStatus.OK).build();
        } catch(FailedUpdateException ex) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> deleteUser(@AuthenticationPrincipal Jwt jwtToken){
        try{
            customerService.deleteUser(jwtToken.getSubject());
            return ResponseEntity.noContent().build();
        } catch(NotFoundException ex){
            throw new NotFoundException("Customer not found");
        }
    }
}
