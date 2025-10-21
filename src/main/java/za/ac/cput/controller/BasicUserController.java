package za.ac.cput.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.domain.BasicUser;
import za.ac.cput.domain.UserType;
import za.ac.cput.service.Impl.BasicUserServiceImpl;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/basic-user")
public class BasicUserController {

    private BasicUserServiceImpl basicUserService;


    @Autowired
    public void setBasicUserService(BasicUserServiceImpl basicUserService) {
        this.basicUserService = basicUserService;
    }


    @PostMapping("/create")
    public ResponseEntity<BasicUser> create(@RequestBody BasicUser user) {
        user.setUserType(UserType.BASIC); // auto-assign enum
        BasicUser saved = basicUserService.create(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/read/{id}")
    public BasicUser read(@PathVariable Long id) {
        return basicUserService.read(id);
    }

    @PutMapping("/update")
    public BasicUser update(@RequestBody BasicUser user) {
        return basicUserService.update(user);
    }

    @GetMapping("/getAll")
    public List<BasicUser> getAll() {
        return basicUserService.getAll();
    }

    // === FIND BY USERNAME ===
    @GetMapping("/findByUsername")
    public ResponseEntity<?> findByUsername(@RequestParam String username) {
        Optional<BasicUser> optionalUser = basicUserService.findByUsername(username.trim());

        if (optionalUser.isPresent()) {
            BasicUser user = optionalUser.get();
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found with username: " + username);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        basicUserService.delete(id);
        return ResponseEntity.ok().build();
    }


}
