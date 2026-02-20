package com.latam.infrastructure.beanconfig;

import com.latam.dbadapter.user.UserRepositoryAdapter;
import com.latam.user.usecase.CreateUserUseCase;
import com.latam.user.usecase.DeleteUserUseCase;
import com.latam.user.usecase.GetUserUseCase;
import com.latam.user.usecase.UpdateUserUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserBeanConfig {

    @Bean
    public GetUserUseCase getUserUseCase(UserRepositoryAdapter userRepositoryAdapter) {
        return new GetUserUseCase(userRepositoryAdapter);
    }

    @Bean
    public CreateUserUseCase createUserUseCase(UserRepositoryAdapter userRepositoryAdapter) {
        return new CreateUserUseCase(userRepositoryAdapter);
    }

    @Bean
    public UpdateUserUseCase updateUserUseCase(UserRepositoryAdapter userRepositoryAdapter) {
        return new UpdateUserUseCase(userRepositoryAdapter);
    }

    @Bean
    public DeleteUserUseCase DeleteUserUseCase(UserRepositoryAdapter userRepositoryAdapter) {
        return new DeleteUserUseCase(userRepositoryAdapter);
    }
}
