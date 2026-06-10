package net.fahd.customer_service.services;

import net.fahd.customer_service.dto.CustomerDTO;
import net.fahd.customer_service.entities.Customer;
import net.fahd.customer_service.exceptions.CustomerNotFoundException;
import net.fahd.customer_service.exceptions.EmailAlreadyExistException;
import net.fahd.customer_service.mapper.CustomerMapper;
import net.fahd.customer_service.repository.CustomerRepository;
//import org.junit.Test;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.*;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceImplTest {
    @Mock
    private CustomerRepository customerRepository;
    @Mock
    private CustomerMapper customerMapper;
    @InjectMocks
    private CustomerServiceImpl underTest;

    @Test
    public void shouldSaveNewCustomer(){
        CustomerDTO customerDTO = CustomerDTO.builder().firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();
        Customer customer = Customer.builder().firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();
        Customer savedCustomer = Customer.builder().id(1L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();
        CustomerDTO expected = CustomerDTO.builder().id(1L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();

        Mockito.when(customerRepository.findByEmail(customerDTO.getEmail())).thenReturn(Optional.empty());
        Mockito.when(customerMapper.fromCustomerDTOToCustomer(customerDTO)).thenReturn(customer);
        Mockito.when(customerRepository.save(customer)).thenReturn(savedCustomer);
        Mockito.when(customerMapper.fromCustomerToCustomerDTO(savedCustomer)).thenReturn(expected);
        CustomerDTO result = underTest.saveNewCustomer(customerDTO);
        assertThat(result).isNotNull();
        assertThat(result).usingRecursiveComparison().isEqualTo(expected);

     }

     @Test
     public void shouldNotSaveNewCustomerWhenEmailExist(){

        CustomerDTO customerDTO = CustomerDTO.builder()
                .firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();
        Customer customer = Customer.builder()
                .id(1L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();
        Mockito.when(customerRepository.findByEmail(customerDTO.getEmail())).thenReturn(Optional.of(customer));
        assertThatThrownBy(() -> underTest.saveNewCustomer(customerDTO))
                .isExactlyInstanceOf(EmailAlreadyExistException.class);
     }

     @Test
     public void shouldGetAllCustomers(){
         List<Customer> customers = List.of(Customer.builder()
                 .id(1L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build(),
                 Customer.builder()
                 .id(2L).firstName("aziz").lastName("ellahia").email("aziz@gmail.com").build()
         );

         List<CustomerDTO> expected = List.of(CustomerDTO.builder()
                         .id(1L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build(),
                 CustomerDTO.builder()
                         .id(2L).firstName("aziz").lastName("ellahia").email("aziz@gmail.com").build()
         );
         Mockito.when(customerRepository.findAll()).thenReturn(customers);
         Mockito.when(customerMapper.fromCustomerListToCustomerDTOList(customers)).thenReturn(expected);
         List<CustomerDTO> allCustomers = underTest.getAllCustomers();
         assertThat(allCustomers).usingRecursiveComparison().isEqualTo(expected);
     }

     @Test
     public void shouldFindCustomerById(){
        Long CustomerId = 1L;
        Customer customer = Customer.builder()
                .id(CustomerId).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();
         CustomerDTO expected = CustomerDTO.builder()
                 .id(1L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();

         Mockito.when(customerRepository.findById(CustomerId)).thenReturn(Optional.of(customer));
         Mockito.when(customerMapper.fromCustomerToCustomerDTO(customer)).thenReturn(expected);
         CustomerDTO result = underTest.getCustomerById(CustomerId);
         assertThat(result).usingRecursiveComparison().isEqualTo(expected);

     }

     @Test
     public void shouldNotFindCustomerById(){
         Long CustomerId = 8L;
         Mockito.when(customerRepository.findById(CustomerId)).thenReturn(Optional.empty());
         assertThatThrownBy(() -> underTest.getCustomerById(CustomerId))
                 .isInstanceOf(CustomerNotFoundException.class);
     }

     @Test
     public void shouldSearchCustomers(){
        String keyword = "f";
         List<Customer> customers = List.of(Customer.builder()
                         .firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build(),
                 Customer.builder()
                         .firstName("aziz").lastName("ellahia").email("aziz@gmail.com").build()
         );

         List<CustomerDTO> expected = List.of(CustomerDTO.builder()
                         .id(1L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build(),
                 CustomerDTO.builder()
                         .id(2L).firstName("aziz").lastName("ellahia").email("aziz@gmail.com").build()
         );

         Mockito.when(customerRepository.findByFirstNameContainsIgnoreCase(keyword)).thenReturn(customers);
         Mockito.when(customerMapper.fromCustomerListToCustomerDTOList(customers)).thenReturn(expected);
         List<CustomerDTO> result = underTest.searchCustomers(keyword);
         assertThat(result).usingRecursiveComparison().isEqualTo(expected);
     }

     @Test
     public void updateCustomer(){
        Long CustomerId = 6L;

        CustomerDTO customerDTO = CustomerDTO.builder()
                .id(6L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();
         Customer customer = Customer.builder()
                 .id(6L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();

         Customer updateCustomer = Customer.builder()
                 .id(6L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();

         CustomerDTO expected = CustomerDTO.builder()
                 .id(6L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();

         Mockito.when(customerRepository.findById(CustomerId)).thenReturn(Optional.of(customer));
         Mockito.when(customerMapper.fromCustomerDTOToCustomer(customerDTO)).thenReturn(updateCustomer);
         Mockito.when(customerRepository.save(Mockito.any(Customer.class))).thenReturn(updateCustomer);
         Mockito.when(customerMapper.fromCustomerToCustomerDTO(updateCustomer)).thenReturn(expected);

         CustomerDTO result = underTest.updateCustomer(CustomerId, customerDTO);
         assertThat(result).isNotNull();
         assertThat(result).usingRecursiveComparison().isEqualTo(expected);

     }

     @Test
     public void ShouldDeleteCustomer(){
        Long CustomerId = 7L;
         Customer customer = Customer.builder()
                 .id(6L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();

         Mockito.when(customerRepository.findById(CustomerId)).thenReturn(Optional.of(customer));
         underTest.deleteCustomer(CustomerId);
         Mockito.verify(customerRepository, Mockito.times(1)).deleteById(CustomerId);
     }

     @Test
     public void shouldNotDeleteCustomerIfNotExist(){
         Long CustomerId = 8L;
         Mockito.when(customerRepository.findById(CustomerId)).thenReturn(Optional.empty());
         assertThatThrownBy(() -> underTest.deleteCustomer(CustomerId)).isInstanceOf(CustomerNotFoundException.class);
     }

}