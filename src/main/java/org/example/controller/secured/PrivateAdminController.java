package org.example.controller.secured;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PrivateAdminController {
    @GetMapping("/admin")
    public String getManagementPage() {
        return "management-page";
    }
}
