package com.banking.customer.service;

import com.banking.customer.dto.CustomerRequest;
import com.banking.customer.dto.CustomerResponse;
import com.banking.customer.entity.Customer;
import com.banking.customer.exception.ResourceNotFoundException;
import com.banking.customer.exception.ValidationException;
import com.banking.customer.mapper.CustomerMapper;
import com.banking.customer.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;
    @Mock
    private CustomerMapper customerMapper;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void createCustomer_shouldSaveValidCustomer() {
        CustomerRequest request = new CustomerRequest();
        request.setEmail("a@example.com");
        request.setAadhaarNumber("1234");
        request.setPanNumber("ABCD1234");

        when(customerRepository.existsByEmail("a@example.com")).thenReturn(false);
        when(customerRepository.existsByAadhaarNumber("1234")).thenReturn(false);
        when(customerRepository.existsByPanNumber("ABCD1234")).thenReturn(false);
        when(customerMapper.toEntity(request)).thenReturn(new Customer());
        when(customerMapper.toResponse(any(Customer.class))).thenReturn(new CustomerResponse());
        when(customerRepository.save(any(Customer.class))).thenAnswer(invocation -> invocation.getArgument(0));

        CustomerResponse response = customerService.createCustomer(request);

        assertNotNull(response);
        verify(customerRepository).save(any(Customer.class));
    }

    @Test
    void createCustomer_shouldThrowWhenDuplicateEmail() {
        CustomerRequest request = new CustomerRequest();
        request.setEmail("a@example.com");
        request.setAadhaarNumber("1234");
        request.setPanNumber("ABCD1234");

        when(customerRepository.existsByEmail("a@example.com")).thenReturn(true);

        ValidationException ex = assertThrows(ValidationException.class, () -> customerService.createCustomer(request));
        assertEquals("Email already exists", ex.getMessage());
    }

    @Test
    void getCustomer_shouldThrowWhenMissing() {
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> customerService.getCustomer(99L));
        assertEquals("Customer not found", ex.getMessage());
    }

    @Test
    void getAllCustomers_shouldReturnList() {
        Customer customer = new Customer();
        when(customerRepository.findAll()).thenReturn(List.of(customer));
        when(customerMapper.toResponse(customer)).thenReturn(new CustomerResponse());

        List<CustomerResponse> responses = customerService.getAllCustomers();

        assertEquals(1, responses.size());
    }
}
