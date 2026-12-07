package org.example.controller.secured;

import org.example.entity.UserRole;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/super-admin")
public class PrivateSuperAdminController {
    private final UserService userService;

    @Autowired
    public PrivateSuperAdminController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/make-user-admin")
    public String makeUserAdmin(@RequestParam int id) {
        var userToBeUpdateOpt = userService.findById(id);
        if (userToBeUpdateOpt.isEmpty())
            return "redirect:/admin";
        var userToBeUpdate = userToBeUpdateOpt.get();

        if (userToBeUpdate.isSuperAdmin())
            return "redirect:/admin";

        userService.updateRole(id, UserRole.ADMIN);
        return "redirect:/admin";
    }
}
