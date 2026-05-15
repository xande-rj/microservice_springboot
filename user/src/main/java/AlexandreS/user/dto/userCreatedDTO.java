package AlexandreS.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record userCreatedDTO(
        @NotBlank
        String name,
        @NotBlank
        @Email
        String email
) {

}
