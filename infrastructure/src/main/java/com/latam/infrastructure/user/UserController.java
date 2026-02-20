package com.latam.infrastructure.user;

import com.latam.domain.user.UserNameExistsException;
import com.latam.domain.user.UserNotFoundException;
import com.latam.user.command.CreateUserCommand;
import com.latam.user.command.UpdateUserCommand;
import com.latam.user.usecase.CreateUserUseCase;
import com.latam.user.usecase.DeleteUserUseCase;
import com.latam.user.usecase.GetUserUseCase;
import com.latam.user.usecase.UpdateUserUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/users")
public class UserController {

    private final GetUserUseCase getUserUseCase;
    private final CreateUserUseCase createUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;

    @PostMapping
    public UserResponse create(@RequestBody @Valid UpsertUserRequest request) throws UserNameExistsException {

        CreateUserCommand command = new CreateUserCommand(
                request.username(),
                request.email(),
                request.firstName(),
                request.lastName(),
                request.role()
        );

        return UserResponse.from(createUserUseCase.create(command));
    }

    @GetMapping()
    public List<UserResponse> findAll() {
        return getUserUseCase.findAll().stream().map(UserResponse::from).toList();
    }

    @PutMapping("/{id}")
    public UserResponse update(@PathVariable UUID id,
                               @Valid @RequestBody UpsertUserRequest request) throws UserNotFoundException {

        UpdateUserCommand command = new UpdateUserCommand(
                request.email(),
                request.firstName(),
                request.lastName(),
                request.role(),
                request.active());

        return UserResponse.from(updateUserUseCase.update(id, command));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) throws UserNotFoundException {
        deleteUserUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public UserResponse findById(@PathVariable UUID id) throws UserNotFoundException {
        return UserResponse.from(getUserUseCase.findById(id));
    }
}
