package net.fahd.customer_service.repository;

import net.fahd.customer_service.entities.Customer;
import org.assertj.core.api.AssertionsForClassTypes;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.*;
import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles("test")
@DataJpaTest //fait automatiquement un rollback après chaque test . Donc chaque test démarre avec une base propre
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customerRepository;

    @BeforeEach
    public void setUp(){
        System.out.println("********************************");
        customerRepository.save(Customer.builder()
                .firstName("Fahd")
                .lastName("Ellahia")
                .email("fahd@gmail.com")
                .build());
        customerRepository.save(Customer.builder()
                .firstName("Kamal")
                .lastName("Ellahia")
                .email("kamal@gmail.com")
                .build());
        customerRepository.save(Customer.builder()
                .firstName("Noura")
                .lastName("Ellahia")
                .email("noura@gmail.com")
                .build());

        System.out.println("********************************");
    }


    @Test
    public void shouldFindCustomerByEmail(){
        String givenEmail="fahd@gmail.com";
        Optional<Customer> result = customerRepository.findByEmail(givenEmail);
        assertThat(result).isPresent();

    }

    @Test
    public void shouldNotFindCustomerByEmail(){

        // Arrange or given => Préparer les données.
        String givenEmail="xxx@hotmail.com";
        // When => Exécuter l’action à tester.
        Optional<Customer> result = customerRepository.findByEmail(givenEmail);
        // Then => Vérifier le résultat.
        assertThat(result).isEmpty();

    }

    @Test
    public void shouldFindCustomerByFirstName(){
        String Keyword = "N";
        List<Customer> expected = List.of(
               Customer.builder()
                        .firstName("Noura")
                        .lastName("Ellahia")
                        .email("noura@gmail.com")
                        .build()
        );
        List<Customer> result = customerRepository.findByFirstNameContainsIgnoreCase(Keyword);
        assertThat(result).isNotNull();
        assertThat(result.size()).isEqualTo(expected.size());
        assertThat(result).usingRecursiveComparison().ignoringFields("id").isEqualTo(expected);

    }

}