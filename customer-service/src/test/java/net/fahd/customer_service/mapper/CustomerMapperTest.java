package net.fahd.customer_service.mapper;

import net.fahd.customer_service.dto.CustomerDTO;
import net.fahd.customer_service.entities.Customer;
import org.assertj.core.api.Assertions;
import org.assertj.core.api.AssertionsForClassTypes;
import org.junit.Test;
import org.modelmapper.ModelMapper;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.*;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerMapperTest {

    //ModelMapper underTest = new ModelMapper();
    CustomerMapper underTest = new CustomerMapper();

    @Test
    public void shouldMapCustomerToCustomerDTO() {
        Customer givenCustomer = Customer.builder()
                .id(1l).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();

        CustomerDTO expected = CustomerDTO.builder()
                .id(1l).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();
        CustomerDTO result = underTest.fromCustomerToCustomerDTO(givenCustomer);

        assertThat(result).isNotNull();
        assertThat(result).usingRecursiveComparison().isEqualTo(expected);

    }

    @Test
    public void shouldMapCustomerDTOToCustomer() {
        CustomerDTO givenCustomer = CustomerDTO.builder()
                .id(1l).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();

        Customer expected = Customer.builder()
                .id(1l).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build();
        Customer result = underTest.fromCustomerDTOToCustomer(givenCustomer);

        assertThat(result).isNotNull();
        assertThat(result).usingRecursiveComparison().isEqualTo(expected);

    }

    @Test
    public void shouldMapListCustomerToListCustomerDTO() {

        List<Customer> givenCustomers = List.of(
                Customer.builder()
                .id(1l).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build(),
                Customer.builder()
                        .id(2l).firstName("imane").lastName("ellahia").email("imane@gmail.com").build(),
                Customer.builder()
                        .id(3l).firstName("ahmed").lastName("ellahia").email("ahmed@gmail.com").build()

        );

        List<CustomerDTO> expected = List.of(
                CustomerDTO.builder()
                        .id(1l).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build(),
                CustomerDTO.builder()
                        .id(2l).firstName("imane").lastName("ellahia").email("imane@gmail.com").build(),
                CustomerDTO.builder()
                        .id(3l).firstName("ahmed").lastName("ellahia").email("ahmed@gmail.com").build()

        );

        List<CustomerDTO> result = underTest.fromCustomerListToCustomerDTOList(givenCustomers);

        assertThat(result).isNotNull();
        assertThat(result).usingRecursiveComparison().isEqualTo(expected);
    }

    @Test
    public void shouldNotMapNullCustomerToCustomerDTO() {
       Customer givenCustomer = null;

       Assertions.assertThatThrownBy(() -> underTest.fromCustomerToCustomerDTO(givenCustomer))
               .isInstanceOf(IllegalArgumentException.class);
    }

}