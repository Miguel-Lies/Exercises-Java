package com.hexagonal.architecture.adapters.input.rest.user;


import com.hexagonal.architecture.application.DTO.request.CreateUserRequest;
import com.hexagonal.architecture.application.DTO.response.CreateUserResponse;
import com.hexagonal.architecture.application.useCases.CRUD.CreateUserUseCase;
import com.hexagonal.architecture.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {


    private final CreateUserUseCase create;

    @PostMapping("/create")
    public ResponseEntity<CreateUserResponse> create(@RequestBody CreateUserRequest request){
        User user=create.execute(request);

        CreateUserResponse response= new CreateUserResponse(
                user.getName(),
                user.getEmail()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
