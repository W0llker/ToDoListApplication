package org.example.controller.secured;

import org.example.entity.User;
import org.example.entity.UserRole;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class PrivateAdminController {
    private final UserService userService;

    @Autowired
    public PrivateAdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String getManagementPage(Model model) {
        var user = userService.getCurrentUser();

        if (user.getRole() == UserRole.SUPER_ADMIN) {
            List<User> candidatesToDelete = userService
                    .findAllByRoleIn((Arrays.asList(UserRole.USER, UserRole.ADMIN)));

            List<User> candidatesToUpdate = candidatesToDelete.stream()
                    .filter(User::isSimpleUser)
                    .toList();

            model.addAttribute("candidatesToDelete", candidatesToDelete);
            model.addAttribute("candidatesToUpdate", candidatesToUpdate);
        } else {
            List<User> candidatesToDelete = userService.findAllByRoleIn((Collections.singleton(UserRole.USER)));
            model.addAttribute("candidatesToDelete", candidatesToDelete);
        }

        model.addAttribute("userName", user.getName());
        return "management-page";
    }

    @PostMapping("/delete-user")
    public String deleteUser(@RequestParam int id) {
        var currentUser = userService.getCurrentUser();
        var userToDeleteOpt = userService.findById(id);
        if (userToDeleteOpt.isEmpty())
            return "redirect:/admin";

        var userToDelete = userToDeleteOpt.get();
        if (userToDelete.isSuperAdmin())
            return "redirect:/admin";
        if (userToDelete.isAdmin() && !currentUser.isSuperAdmin())
            return "redirect:/admin";
        userService.delete(id);
        return "redirect:/admin";
    }
}
