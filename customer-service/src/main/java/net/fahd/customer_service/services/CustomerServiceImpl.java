package net.fahd.customer_service.services;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import net.fahd.customer_service.dto.CustomerDTO;
import net.fahd.customer_service.entities.Customer;
import net.fahd.customer_service.exceptions.CustomerNotFoundException;
import net.fahd.customer_service.exceptions.EmailAlreadyExistException;
import net.fahd.customer_service.mapper.CustomerMapper;
import net.fahd.customer_service.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository customerRepository;
    private CustomerMapper customerMapper;

    public CustomerServiceImpl(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    @Override
    public CustomerDTO saveNewCustomer(CustomerDTO customerDTO) throws EmailAlreadyExistException {
        log.info("Saving new Customer {}", customerDTO.toString());
        Optional<Customer> byEmail = customerRepository.findByEmail(customerDTO.getEmail());
        if(byEmail.isPresent()) {
            log.error("This email %s already exists", customerDTO.getEmail());
            throw new EmailAlreadyExistException();
        }
        Customer customerToSave = customerMapper.fromCustomerDTOToCustomer( customerDTO);
        Customer customerSaved = customerRepository.save(customerToSave);
        CustomerDTO result = customerMapper.fromCustomerToCustomerDTO(customerSaved);
        return result;
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {
        List<Customer> allCustomers = customerRepository.findAll();
        return customerMapper.fromCustomerListToCustomerDTOList(allCustomers);
    }

    @Override
    public CustomerDTO getCustomerById(Long id) throws CustomerNotFoundException {
        Optional<Customer> customer = customerRepository.findById(id);
        if(customer.isEmpty()) {
            log.error("Customer with id {} does not exist", id);
            throw new CustomerNotFoundException();

        }
        return customerMapper.fromCustomerToCustomerDTO(customer.get());
    }

    @Override
    public List<CustomerDTO> searchCustomers(String keyword) {
        List<Customer> customers = customerRepository.findByFirstNameContainsIgnoreCase(keyword);
        return customerMapper.fromCustomerListToCustomerDTOList(customers);
    }

    @Override
    public CustomerDTO updateCustomer(Long id, CustomerDTO customerDTO) throws CustomerNotFoundException {
        Optional<Customer> customer = customerRepository.findById(id);
        if(customer.isEmpty()) {
            log.error("Customer with id {} does not exist", id);
            throw new CustomerNotFoundException();
        }

        customerDTO.setId(id);
        Customer customerToUpdate = customerMapper.fromCustomerDTOToCustomer(customerDTO);
        Customer updateCustomer = customerRepository.save(customerToUpdate);
        CustomerDTO result = customerMapper.fromCustomerToCustomerDTO(updateCustomer);
        return result;
    }

    @Override
    public void deleteCustomer(Long id) throws CustomerNotFoundException {
        Optional<Customer> customer = customerRepository.findById(id);
        if(customer.isEmpty()) {
            log.error("Customer with id {} does not exist", id);
            throw new CustomerNotFoundException();
        }
        customerRepository.deleteById(id);

    }
}
