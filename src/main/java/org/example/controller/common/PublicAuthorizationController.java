package org.example.controller.common;


import org.example.entity.User;
import org.example.entity.UserRole;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class PublicAuthorizationController {

    private final UserService userService;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    private final AuthenticationManager authenticationManager;

    private final SecurityContextRepository securityContextRepository;

    @Autowired
    public PublicAuthorizationController(UserService userService,
                                         BCryptPasswordEncoder bCryptPasswordEncoder,
                                         AuthenticationManager authenticationManager,
                                         SecurityContextRepository securityContextRepository) {
        this.userService = userService;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.authenticationManager = authenticationManager;
        this.securityContextRepository = securityContextRepository;
    }

    @GetMapping("/login")
    public String getLoginPage(Model model, @RequestParam(required = false) String error) {
        if (error != null) {
            model.addAttribute("error", true);
        }
        return "login-page";
    }

    @GetMapping("/registration")
    public String getRegistrationPage() {
        return "registration-page";
    }

    @PostMapping("/registration")
    public String createUserAccount(@RequestParam String name,
                                    @RequestParam String email,
                                    @RequestParam String password,
                                    HttpServletRequest request,
                                    HttpServletResponse response) {
        var newPassword = bCryptPasswordEncoder.encode(password);
        userService.save(new User(name, email, newPassword, UserRole.USER));

        Authentication authentication = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(email, password));
        // 1. Создаём новый пустой SecurityContext
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        // 2. Кладём в него успешно аутентифицированного пользователя
        context.setAuthentication(authentication);
        // 3. Привязываем контекст к текущему запросу
        SecurityContextHolder.setContext(context);
        // позволяет авторизацию сохранять между запросами
        securityContextRepository.saveContext(context, request, response);

        return "redirect:/account";
    }
}
