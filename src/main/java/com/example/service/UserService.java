package com.example.service;

import com.example.entity.User;
import com.example.exception.user.UserException;
import com.example.exception.user.UserExceptionEnum;
import com.example.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User registerUser(User user) throws RuntimeException {
        boolean emailExists = userRepository.existsByEmail(user.getEmail());
        if (emailExists) {
            throw new UserException(UserExceptionEnum.EMAIL_ALREADY_EXISTS);
        }
        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserException(UserExceptionEnum.USER_NOT_FOUND));
    }
}
