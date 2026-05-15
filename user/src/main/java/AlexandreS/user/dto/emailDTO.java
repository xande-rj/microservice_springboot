package AlexandreS.user.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.UUID;

@NoArgsConstructor
@Setter
@Getter
public class emailDTO implements Serializable {
    private UUID emailId;
    private String emailTo;
    private String subject;
    private String text;
}
