package AlexandreS.user.controller;

import AlexandreS.user.dto.userCreatedDTO;
import AlexandreS.user.model.userModel;
import AlexandreS.user.service.userService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class userController {

    private final userService service;

    public userController(userService userService){
        this.service = userService;
    }

    @PostMapping("/user")
    public ResponseEntity<userModel> saveUser(@Valid @RequestBody userCreatedDTO data){
        userModel user = new userModel();
        BeanUtils.copyProperties(data,user);
        return  ResponseEntity.status(HttpStatus.CREATED).body(service.saveUser(user));
    }
}
