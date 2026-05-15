package AlexandreS.email.consumer;

import AlexandreS.email.dto.emailDTO;
import AlexandreS.email.model.emailModel;
import AlexandreS.email.service.emailService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.BeanUtils;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import tools.jackson.databind.util.BeanUtil;

@Component
public class emailConsumer {

    final emailService service;

    public emailConsumer(emailService emailService){
        this.service = emailService;
    }

@RabbitListener(queues = "${broker.queue.email.name}")
    public void listEmail(@Payload emailDTO data){
    emailModel emailModel = new emailModel();
    emailModel.setEmailTo(data.emailTo());
    emailModel.setSubject(data.subject());
    emailModel.setText(data.text());

    service.sendEmail(emailModel);
}
}
