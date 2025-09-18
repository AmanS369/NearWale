package com.example.nearwale.account.controller;

import com.example.nearwale.account.dto.UserAccountDto;
import com.example.nearwale.account.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/public")
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody UserAccountDto userAccountDto) {
        UserAccountDto responseDto = accountService.signUp(userAccountDto);
        log.info("signinu");
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Signup successful!");
        response.put("user", responseDto);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserAccountDto userAccountDto){
        log.info("IN login");
        String token = accountService.login(userAccountDto);
        return  ResponseEntity.ok(token);
    }


}
