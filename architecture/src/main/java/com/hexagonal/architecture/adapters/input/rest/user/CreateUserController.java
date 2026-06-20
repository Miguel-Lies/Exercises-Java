package com.hexagonal.architecture.adapters.input.rest.user;


import com.hexagonal.architecture.application.DTO.request.CreateUserRequest;
import com.hexagonal.architecture.application.DTO.request.LoginUserRequest;
import com.hexagonal.architecture.application.DTO.response.CreateUserResponse;
import com.hexagonal.architecture.application.DTO.response.LoginUserResponse;
import com.hexagonal.architecture.application.layer.CreateUserResult;
import com.hexagonal.architecture.application.layer.LoginUserResult;
import com.hexagonal.architecture.application.useCases.CRUD.CreateUserUseCase;
import com.hexagonal.architecture.application.useCases.Login.LoginUserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class CreateUserController {


    private final CreateUserUseCase create;
    private final LoginUserUseCase login;

    @PostMapping("/create")
    public ResponseEntity<CreateUserResponse> create(@RequestBody CreateUserRequest request){
        CreateUserResult result=create.execute(request);

        CreateUserResponse response= new CreateUserResponse(
                result.getUser().getName(),
                result.getUser().getEmail(),
                result.getToken());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginUserResponse> login(@RequestBody LoginUserRequest request){
        LoginUserResult result=login.execute(request);

        LoginUserResponse response=new LoginUserResponse(
                result.getUser().getName(),
                result.getUser().getEmail(),
                result.getToken());

        return ResponseEntity.ok(response);
    }
}
