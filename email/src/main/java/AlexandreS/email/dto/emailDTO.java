package AlexandreS.email.dto;

import java.util.UUID;

public record emailDTO(
        UUID emailId,
        String emailTo,
        String subject,
        String text
) {
}
