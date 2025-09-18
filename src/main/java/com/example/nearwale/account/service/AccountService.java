package com.example.nearwale.account.service;

import com.example.nearwale.account.dto.UserAccountDto;
import com.example.nearwale.account.entity.Role;
import com.example.nearwale.account.entity.User;
import com.example.nearwale.account.repository.UserRepository;
import com.example.nearwale.config.JwtService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class AccountService {

    private final UserRepository userRepository;

    private final JwtService jwtService;

    public String login(UserAccountDto userAccountDto) {
        if (userAccountDto.getEmail() != null && userAccountDto.getPassword() != null) {
            Optional<User> user = userRepository.findByEmailAndPassword(
                    userAccountDto.getEmail(), userAccountDto.getPassword());

            if (user.isPresent()) {
                List<String> roleStrings = user.get().getRoles().stream()
                        .map(Role::name) // convert enum to string
                        .collect(Collectors.toList());
                String token = jwtService.generateToken(user.get().getEmail(), roleStrings);

                return token;
            }
        }
        throw new RuntimeException("Invalid credentials!");
    }

    public UserAccountDto signUp(UserAccountDto userAccountDto) {
        if (userRepository.findByEmail(userAccountDto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists!");
        }
        User newUser = User.builder()
                .name(userAccountDto.getName())
                .email(userAccountDto.getEmail())
                .password(userAccountDto.getPassword()) // TODO: hash before saving
                .roles(userAccountDto.getRoles()) // 👈 default role
                .build();

        userRepository.save(newUser);
        List<String> roleStrings = newUser.getRoles().stream()
                .map(Role::name)
                .collect(Collectors.toList());

        String token = jwtService.generateToken(newUser.getEmail(), roleStrings);

        return UserAccountDto.builder()
                .name(newUser.getName())
                .email(newUser.getEmail())
                .token(token)

                .build();
    }



}
