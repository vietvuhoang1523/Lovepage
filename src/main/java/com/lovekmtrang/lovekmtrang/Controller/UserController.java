package com.lovekmtrang.lovekmtrang.Controller;

import com.lovekmtrang.lovekmtrang.DTO.ChangePasswordRequest;
import com.lovekmtrang.lovekmtrang.DTO.UpdateDisplaynameRequest;
import com.lovekmtrang.lovekmtrang.DTO.UserReponse;
import com.lovekmtrang.lovekmtrang.Entity.User;
import com.lovekmtrang.lovekmtrang.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserReponse> getMe(Principal principal) {
        User user = userService.getByUsernameOrThrow(principal.getName());
        return ResponseEntity.ok(new UserReponse(user.getId(), user.getUsername(), user.getDisplayName()));
    }

    @PutMapping("/me")
    public ResponseEntity<UserReponse> updateDisplayName(@RequestBody UpdateDisplaynameRequest req, Principal principal) {
        User update = userService.updateDisplayName(principal.getName(), req.getDisplayname());
        return ResponseEntity.ok(new UserReponse(update.getId(), update.getUsername(), update.getDisplayName()));

    }
    @PutMapping("/me/password")
    public ResponseEntity<UserReponse> changePassword(@RequestBody ChangePasswordRequest req, Principal principal) {
        userService.changePassword(principal.getName(), req.getOldPassword(), req.getNewPassword());
        return ResponseEntity.noContent().build();
    }
}
