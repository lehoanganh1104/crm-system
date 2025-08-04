package com.example.application.mapper;

import com.example.application.dto.request.UserCreateRequest;
import com.example.application.dto.response.UserResponse;
import com.example.domain.model.User;
import com.example.domain.valueobject.Email;
import com.example.domain.valueobject.Username;
import java.util.Set;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-04T09:37:43+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.7 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toUser(UserCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        User user = new User();

        return user;
    }

    @Override
    public UserResponse toResponse(User user) {
        if ( user == null ) {
            return null;
        }

        Username username = null;
        String fullName = null;
        Email email = null;
        String phoneNumber = null;
        String address = null;
        Set<String> roles = null;

        UserResponse userResponse = new UserResponse( username, fullName, email, phoneNumber, address, roles );

        return userResponse;
    }
}
