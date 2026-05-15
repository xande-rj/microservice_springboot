package AlexandreS.email.service;

import AlexandreS.email.enums.StatusEmail;
import AlexandreS.email.model.emailModel;
import AlexandreS.email.repository.emailRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class emailService {
    private  final emailRepository repository;

    private final JavaMailSender mailSender;

    public emailService(emailRepository emailRepository, JavaMailSender javaMailSender){
        this.repository =  emailRepository;
        this.mailSender = javaMailSender;
    }

    @Value("${spring.mail.username}")
    private String emailFrom;

    @Transactional
    public emailModel sendEmail( emailModel model){
        try{

            model.setSendDataEmail(LocalDateTime.now());
            model.setEmailfrom(emailFrom);

            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
            simpleMailMessage.setTo(model.getEmailTo());
            simpleMailMessage.setSubject(model.getSubject());
            simpleMailMessage.setText(model.getText());
            mailSender.send(simpleMailMessage);

            model.setStatusEmail(StatusEmail.SEND);

        } catch (MailException e) {
            model.setStatusEmail(StatusEmail.ERRO);
            throw new RuntimeException(e);
        }

        return repository.save(model);
    }

}
