package net.fahd.customer_service.mapper;

import net.fahd.customer_service.dto.CustomerDTO;
import net.fahd.customer_service.entities.Customer;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerMapper {
    private ModelMapper modelMapper = new ModelMapper();

    public CustomerDTO fromCustomerToCustomerDTO(Customer customer){
        return modelMapper.map( customer, CustomerDTO.class );
    }

    public Customer fromCustomerDTOToCustomer(CustomerDTO customerDTO){
        return modelMapper.map( customerDTO, Customer.class );
    }

    public List<CustomerDTO> fromCustomerListToCustomerDTOList(List<Customer> customerList){
        return customerList.stream().map(customer -> modelMapper.map(customer,CustomerDTO.class)).collect(Collectors.toList());
    }

}
