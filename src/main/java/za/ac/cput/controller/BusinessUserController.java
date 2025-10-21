package za.ac.cput.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.domain.BusinessUser;
import za.ac.cput.domain.ProUser;
import za.ac.cput.domain.UserType;
import za.ac.cput.service.Impl.BusinessUserServiceImpl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/business-user")
public class BusinessUserController {

    private BusinessUserServiceImpl businessUserService;

    @Autowired
    public void setBusinessUserService(BusinessUserServiceImpl businessUserService) {
        this.businessUserService = businessUserService;
    }

    @PostMapping("/create")
    public ResponseEntity<BusinessUser> create(@RequestBody BusinessUser user) {
        user.setUserType(UserType.BUSINESS); // auto-assign enum
        BusinessUser saved = businessUserService.create(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);

    }

    @GetMapping("/read/{id}")
    public BusinessUser read(@PathVariable Long id) {
        return businessUserService.read(id);
    }

    @PutMapping("/update")
    public BusinessUser update(@RequestBody BusinessUser user) {
        return businessUserService.update(user);
    }

    @GetMapping("/getAll")
    public List<BusinessUser> getAll() {
        return businessUserService.getAll();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        businessUserService.delete(id);
        return ResponseEntity.ok().build();
    }
    // === FIND BY EMAIL ===
    @GetMapping("/findByEmail")
    public ResponseEntity<?> findByEmail(@RequestParam String email) {
        Optional<BusinessUser> optionalUser = businessUserService.findByEmail(email.trim());

        if (optionalUser.isPresent()) {
            BusinessUser user = optionalUser.get();
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found with username: " + email);
        }
    }
    // === FIND BY USERNAME ===
    @GetMapping("/findByUsername")
    public ResponseEntity<?> findByUsername(@RequestParam String username) {
        Optional<BusinessUser> optionalUser = businessUserService.findByUsername(username.trim());

        if (optionalUser.isPresent()) {
            BusinessUser user = optionalUser.get();
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found with username: " + username);
        }
    }

}
