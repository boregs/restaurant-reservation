package com.bookingtable.api.service.customer;

import com.bookingtable.api.dto.customer.CustomerCreateRequest;
import com.bookingtable.api.dto.customer.CustomerGetRequest;
import com.bookingtable.api.dto.customer.CustomerGetResponse;
import com.bookingtable.api.exception.MissingObjectIdentifier;
import com.bookingtable.api.interfaces.customer.ICustomerRepository;
import com.bookingtable.api.model.customer.Customer;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CustomerService {
    private final ICustomerRepository customerRepository;

    public CustomerService(ICustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerGetResponse getUser(String uuid){
        UUID parsedUuid = UUID.fromString(uuid);
        Customer customer = customerRepository.findByUuid(parsedUuid);

        if (customer == null)
            throw new NotFoundException("Customer not found");

        CustomerGetResponse customerDto = new CustomerGetResponse(
                customer.getUuid(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getCreatedAt()
        );

        return customerDto;
    }

    public void registerNewUser(CustomerCreateRequest request){
        try{
            Customer customer = new Customer(
                    0,
                    null,
                    null,
                    null,
                    request.email(),
                    request.firstName(),
                    request.lastName(),
                    request.phone(),
                    null,
                    null,
                    null
            );

            customerRepository.saveAndFlush(customer);
        } catch(DataIntegrityViolationException e){
            throw new EmailAlreadyUsedException(e);
        }
    }

    public CustomerGetResponse getUser(String uuid){
        UUID parsedUuid = UUID.fromString(uuid);
        return customerRepository.findByUuid(parsedUuid);
    }
}
