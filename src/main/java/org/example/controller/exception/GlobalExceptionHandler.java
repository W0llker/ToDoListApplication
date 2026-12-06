package org.example.controller.exception;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@ControllerAdvice
//ErrorController позволяет нам убрать дефолтную реализацию по умолчанию (обработчик ошибок) и освободит нам url /error
public class GlobalExceptionHandler implements ErrorController {
    @RequestMapping("/error")
    public String redirectToSpecificErrorPage(HttpServletResponse response) {
        return switch (HttpStatus.valueOf(response.getStatus())) {
            case FORBIDDEN -> "redirect:/error/403";
            case NOT_FOUND -> "redirect:/error/404";
            default -> "redirect:/error/500";
        };
    }

    @RequestMapping("/error/500")
    public String getErrorPage() {
        return "common-error-page";
    }

    @RequestMapping(value = "/error/403")
    public String getForbiddenErrorPage() {
        return "forbidden-error-page";
    }

    @RequestMapping("/error/404")
    public String getNotFoundErrorPage() {
        return "not-found-error-page";
    }

    @ExceptionHandler(Throwable.class)
    public String handleThrowable(Throwable throwable) {
        return "redirect:/error/500";
    }
}
