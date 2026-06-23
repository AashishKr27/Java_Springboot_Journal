package five.ashishkr.journal.controller;

import five.ashishkr.journal.entity.User;
import five.ashishkr.journal.repository.UserRepository;
import five.ashishkr.journal.service.UserService;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public ResponseEntity<@NonNull Object> getUsers() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String username = auth.getName();
            return new ResponseEntity<>(userService.findByUsername(username), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.BAD_GATEWAY);
        }
    }

    @PutMapping()
    public ResponseEntity<@NonNull String> updateUser(@RequestBody User newUser) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String username = auth.getName();

            User oldUser = userService.findByUsername(username);

            oldUser.setUsername(!newUser.getUsername().isEmpty() ? newUser.getUsername() : oldUser.getUsername());
            oldUser.setPassword(!newUser.getPassword().isEmpty() ? newUser.getPassword() : oldUser.getPassword());
            userService.saveNewUser(oldUser);

            return new ResponseEntity<>("User updated successfully", HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>("Failed to update field", HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping
    public ResponseEntity<@NonNull String> deleteAllUsers() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            boolean flag = userRepository.deleteByUsername(auth.getName());
            if(flag) return new ResponseEntity<>("User deleted successfully", HttpStatus.OK);
            return new ResponseEntity<>("Failed to delete user", HttpStatus.BAD_REQUEST);

        } catch (Exception e) {
            return new ResponseEntity<>("", HttpStatus.BAD_GATEWAY);
        }
    }
}
