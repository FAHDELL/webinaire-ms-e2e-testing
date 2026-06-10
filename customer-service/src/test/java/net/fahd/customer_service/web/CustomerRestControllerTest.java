package net.fahd.customer_service.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import net.fahd.customer_service.dto.CustomerDTO;
import net.fahd.customer_service.exceptions.CustomerNotFoundException;
import net.fahd.customer_service.services.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.List;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ActiveProfiles("test")
@WebMvcTest(CustomerRestController.class)
class CustomerRestControllerTest {

    @MockBean
    private CustomerService  customerService;

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    List<CustomerDTO> customers;

    @BeforeEach
    void setUp() {
        this.customers = List.of(
                CustomerDTO.builder()
                        .id(1L).firstName("fahd").lastName("ellahia").email("fahd@gmail.com").build(),
                CustomerDTO.builder()
                        .id(2L).firstName("imane").lastName("ellahia").email("imane@gmail.com").build(),
                CustomerDTO.builder()
                        .id(3L).firstName("aziz").lastName("ellahia").email("aziz@gmail.com").build()
        );

    }

    @Test
    public void shouldGetAllCustomers() throws Exception {
        Mockito.when(customerService.getAllCustomers()).thenReturn(customers);
        mockMvc.perform(MockMvcRequestBuilders.get("/api/customers"))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(objectMapper.writeValueAsString(customers)))
                //.andExpect(MockMvcResultMatchers.jsonPath("$.size()", Matchers.is(3)));
                .andExpect(MockMvcResultMatchers.jsonPath("$.size()").value(3));
    }

    @Test
    public void shouldGetCustomerById() throws Exception{
        Long id = 1L;
        Mockito.when(customerService.getCustomerById(id)).thenReturn(customers.get(0));
        mockMvc.perform(MockMvcRequestBuilders.get("/api/customers/" + id))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(objectMapper.writeValueAsString(customers.get(0))));
    }

    @Test
    public void shouldNotGetCustomerByInvalidId() throws Exception{
        Long id = 1L;
        Mockito.when(customerService.getCustomerById(id)).thenThrow(CustomerNotFoundException.class);
        mockMvc.perform(MockMvcRequestBuilders.get("/api/customers/" + id))
                .andExpect(status().isNotFound())
                .andExpect(MockMvcResultMatchers.content().string(""));

    }

    @Test
    public void searchCustomers() throws Exception{
        String keyword = "f";
        Mockito.when(customerService.searchCustomers(keyword)).thenReturn(customers);
        mockMvc.perform(MockMvcRequestBuilders.get("/api/customers/search?keyword="+keyword))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(objectMapper.writeValueAsString(customers)))
                .andExpect(MockMvcResultMatchers.jsonPath("$.size()").value(3));
    }

    @Test
    public void shouldSaveCustomer() throws Exception{
//        CustomerDTO customerDTO = customers.get(0);
//        String expected = """
//                {
//                    "id": 1" ,"firstName": "fahd" ,"lastName": "ellahia", "email": "fahd@gmail.com"
//                }
//                """;
//
//        Mockito.when(customerService.saveNewCustomer(Mockito.any())).thenReturn(customers.get(0));
//        mockMvc.perform(MockMvcRequestBuilders.post("/api/customers")
//                        .contentType(MediaType.APPLICATION_JSON_VALUE)
//                        .content(objectMapper.writeValueAsString(customerDTO)))
//                .andDo(MockMvcResultHandlers.print())
//                .andExpect(MockMvcResultMatchers.status().isCreated())
//                .andExpect(MockMvcResultMatchers.content().json(expected));

        CustomerDTO request = CustomerDTO.builder()
                .firstName("fahd")
                .lastName("ellahiaaa")
                .email("fahd@gmail.com")
                .build();

        CustomerDTO response = CustomerDTO.builder()
                .id(1L)
                .firstName("fahd")
                .lastName("ellahiaaa")
                .email("fahd@gmail.com")
                .build();

        Mockito.when(customerService.saveNewCustomer(Mockito.any(CustomerDTO.class)))
                .thenReturn(response);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(MockMvcResultMatchers.content().json(objectMapper.writeValueAsString(response)));
    }

    @Test
    public void TestUpdateCustomer()  throws Exception{
        Long customerId = 1L;
        CustomerDTO customerDTO = customers.get(0);
        Mockito.when(customerService.updateCustomer(
                Mockito.eq(customerId),
                Mockito.any(CustomerDTO.class)
        )).thenReturn(customerDTO);
        mockMvc.perform(MockMvcRequestBuilders.put("/api/customers/{id}", customerId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(customerDTO))
        )
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(objectMapper.writeValueAsString(customerDTO)));

    }

    @Test
    public void shouldDeleteCustomer() throws Exception{
        Long customerId = 1L;
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/customers/{id}", customerId))
                .andExpect(status().isNoContent());
    }

}