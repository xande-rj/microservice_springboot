package AlexandreS.user.producer;

import AlexandreS.user.dto.emailDTO;
import AlexandreS.user.model.userModel;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class userProducer {
    private final RabbitTemplate template;

    @Value("${broker.queue.email.name}")
    private String routingKey;

    public userProducer(RabbitTemplate rabbitTemplate) {
        this.template = rabbitTemplate;
    }

    public void sendMessage(userModel data) {

        emailDTO emailDTO = new emailDTO();

        emailDTO.setEmailId(data.getId());
        emailDTO.setEmailTo(data.getEmail());
        emailDTO.setSubject("Email cadastrado com sucesso");
        emailDTO.setText(data.getName() + " Bem-vindo");


        template.convertAndSend("", routingKey, emailDTO);
    }
}
