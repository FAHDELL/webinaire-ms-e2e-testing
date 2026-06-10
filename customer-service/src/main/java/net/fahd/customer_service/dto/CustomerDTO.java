package net.fahd.customer_service.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;


@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class CustomerDTO {

    private Long  id;
    @NotEmpty
    @Size(min = 2)
    private String firstName;
    @NotEmpty
    @Size(min = 8)
    private String lastName;
    @Email
    private String email;
}
