package AlexandreS.user.service;

import AlexandreS.user.model.userModel;
import AlexandreS.user.producer.userProducer;
import AlexandreS.user.repository.userRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class userService {

    private final userRepository reposity;
    private final userProducer producer;

    public userService(userRepository userRepository,userProducer userProducer){

        this.reposity = userRepository;
        this.producer = userProducer;
    }

    @Transactional
    public userModel saveUser(userModel user){
        userModel userModel  = this.reposity.save(user);
        this.producer.sendMessage(userModel);
        return userModel;
    }
}
