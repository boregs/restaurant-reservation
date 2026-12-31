package com.bookingtable.api.service.customer;

import com.bookingtable.api.dto.customer.CustomerCreateRequest;
import com.bookingtable.api.dto.customer.CustomerGetResponse;
import com.bookingtable.api.dto.customer.CustomerUpdateRequest;
import com.bookingtable.api.exception.EmailAlreadyUsedException;
import com.bookingtable.api.exception.FailedUpdateException;
import com.bookingtable.api.exception.NotFoundException;
import com.bookingtable.api.interfaces.customer.ICustomerRepository;
import com.bookingtable.api.model.customer.Customer;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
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

    @Transactional
    public void updateUser(String uuid, CustomerUpdateRequest request){
        try{
            Customer customer = customerRepository.findByUuid(UUID.fromString(uuid));

            if (customer == null)
                throw new NotFoundException("Customer not found");

            customer = new Customer(
                    customer.getId(),
                    customer.getCreatedAt(),
                    Instant.now(),
                    customer.getUuid(),
                    request.email() == null || request.email().isBlank() ? customer.getEmail() : request.email(),
                    request.firstName() == null || request.firstName().isBlank() ? customer.getFirstName() : request.firstName(),
                    request.lastName() == null || request.lastName().isBlank() ? customer.getLastName() : request.lastName(),
                    request.phone() == null || request.phone().isBlank() ? customer.getPhone() : request.phone(),
                    customer.getEmailVerifiedAt(),
                    customer.getLastBookingAt(),
                    customer.getAnonymizedAt()
            );

            customerRepository.saveAndFlush(customer);
        } catch (DataIntegrityViolationException ex) {
            throw new FailedUpdateException(ex.toString());
        }
    }

    @Transactional
    public void deleteUser(String uuid){
        UUID parsedUuid = UUID.fromString(uuid);

        if (customerRepository.deleteByUuid(parsedUuid) == 0)
            throw new NotFoundException("Customer not found");
    }
}
