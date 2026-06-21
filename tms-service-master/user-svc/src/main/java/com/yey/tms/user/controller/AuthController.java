package com.yey.tms.user.controller;

import com.yey.tms.common.ApiResponse;
import com.yey.tms.common.PageResult;
import com.yey.tms.user.entity.User;
import com.yey.tms.user.pojo.vo.UserVO;
import com.yey.tms.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author yey
 * @since 2026-05-14
 */
@RestController
public class AuthController {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final Map<String, String> tokens = new ConcurrentHashMap<>();

    public AuthController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping(value = "/login", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ApiResponse<String> login(@RequestParam("username") String username,
                                     @RequestParam("password") String password) {
        User user = userService.findByUsername(username);
        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("用户名或密码错误");
        }
        String token = UUID.randomUUID().toString().replace("-", "");
        tokens.put(token, user.getUsername());
        return ApiResponse.ok(token);
    }

    @PostMapping("/refresh-token")
    public ApiResponse<Map<String, Object>> refreshToken(HttpServletRequest request) {
        String token = request.getHeader("Token");
        String username = tokens.getOrDefault(token, "");
        String accessToken = UUID.randomUUID().toString().replace("-", "");
        if (!username.isBlank()) {
            tokens.put(accessToken, username);
        }
        return ApiResponse.ok(Map.of(
                "accessToken", accessToken,
                "refreshToken", UUID.randomUUID().toString().replace("-", ""),
                "expires", LocalDateTime.now().plusMinutes(30).toString()
        ));
    }

    @GetMapping("/mine")
    public ApiResponse<Map<String, Object>> mine(HttpServletRequest request) {
        String token = request.getHeader("Token");
        String username = tokens.get(token);
        User user = username == null ? null : userService.findByUsername(username);
        UserVO vo = user == null ? null : userService.toVO(user);
        return ApiResponse.ok(Map.of(
                "avatar", "",
                "username", vo == null ? "admin" : vo.getUsername(),
                "nickname", vo == null ? "admin" : vo.getUsername(),
                "email", vo == null || vo.getEmail() == null ? "" : vo.getEmail(),
                "phone", vo == null || vo.getPhone() == null ? "" : vo.getPhone(),
                "description", "TMS user"
        ));
    }

    @GetMapping("/mine-logs")
    public ApiResponse<PageResult<Map<String, Object>>> mineLogs() {
        return ApiResponse.ok(PageResult.of(List.of(), 0, 10, 1));
    }
}