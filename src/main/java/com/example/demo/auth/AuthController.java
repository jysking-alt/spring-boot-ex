package com.example.demo.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto loginDto) {
        // 실제 운영계에서는 DB 조회 및 BCrypt 암호 검증 로직이 들어갑니다.
        if ("admin@domain.com".equals(loginDto.getEmail())) {
            // 관리자 로그인 성공 가정 응답
            return ResponseEntity.ok(Map.of(
                    "accessToken", "mock-jwt-token-for-admin",
                    "user", Map.of("name", "최고관리자", "role", "ADMIN")
            ));
        } else {
            // 일반 사용자 로그인 성공 가정 응답
            return ResponseEntity.ok(Map.of(
                    "accessToken", "mock-jwt-token-for-user",
                    "user", Map.of("name", "홍길동", "role", "USER")
            ));
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        return ResponseEntity.ok(Map.of("message", "로그아웃 성공"));
    }
}
