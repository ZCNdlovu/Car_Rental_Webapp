package za.ac.cput.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.domain.ProUser;
import za.ac.cput.domain.UserType;
import za.ac.cput.service.Impl.ProUserServiceImpl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/pro-user")
public class ProUserController {

    private ProUserServiceImpl proUserService;

    @Autowired
    public void setProUserService(ProUserServiceImpl proUserService) {
        this.proUserService = proUserService;
    }

    @PostMapping("/create")
    public ResponseEntity<ProUser> create(@RequestBody ProUser user) {
        user.setUserType(UserType.PRO); // auto-assign enum
        ProUser saved = proUserService.create(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/read/{id}")
    public ProUser read(@PathVariable Long id) {
        return proUserService.read(id);
    }

    @PutMapping("/update")
    public ProUser update(@RequestBody ProUser user) {
        return proUserService.update(user);
    }

    @GetMapping("/getAll")
    public List<ProUser> getAll() {
        return proUserService.getAll();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        proUserService.delete(id);
        return ResponseEntity.ok().build();
    }
    // === FIND BY EMAIL ===
    @GetMapping("/findByEmail")
    public ResponseEntity<?> findByEmail(@RequestParam String email) {
        Optional<ProUser> optionalUser = proUserService.findByEmail(email.trim());

        if (optionalUser.isPresent()) {
            ProUser user = optionalUser.get();
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found with username: " + email);
        }
    }
    // === FIND BY USERNAME ===
    @GetMapping("/findByUsername")
    public ResponseEntity<?> findByUsername(@RequestParam String username) {
        Optional<ProUser> optionalUser = proUserService.findByUsername(username.trim());

        if (optionalUser.isPresent()) {
            ProUser user = optionalUser.get();
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found with username: " + username);
        }
    }

}
