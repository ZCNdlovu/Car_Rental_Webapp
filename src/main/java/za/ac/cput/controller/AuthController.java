package za.ac.cput.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.domain.BasicUser;
import za.ac.cput.domain.BusinessUser;
import za.ac.cput.domain.ProUser;
import za.ac.cput.domain.UserType;
import za.ac.cput.domain.dto.LoginRequest;
import za.ac.cput.service.Impl.BasicUserServiceImpl;
import za.ac.cput.service.Impl.BusinessUserServiceImpl;
import za.ac.cput.service.Impl.ProUserServiceImpl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final BasicUserServiceImpl basicUserService;
    private final ProUserServiceImpl proUserService;
    private final BusinessUserServiceImpl businessUserService;

    @Autowired
    public AuthController(BasicUserServiceImpl basicUserService,
                          ProUserServiceImpl proUserService,
                          BusinessUserServiceImpl businessUserService) {
        this.basicUserService = basicUserService;
        this.proUserService = proUserService;
        this.businessUserService = businessUserService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        String email = loginRequest.getEmail();
        String password = loginRequest.getPassword();

        System.out.println("Login attempt - Email: " + email + ", Password: " + password);

        // Trim and validate input
        String trimmedEmail = email != null ? email.trim() : "";
        String trimmedPassword = password != null ? password.trim() : "";

        if (trimmedEmail.isEmpty() || trimmedPassword.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Email and password are required");
        }

        try {
            // 1. Try Basic User
            List<BasicUser> basicUsers = basicUserService.findByEmailAndPassword(trimmedEmail, trimmedPassword);
            System.out.println("Basic users found: " + basicUsers.size());
            if (!basicUsers.isEmpty()) {
                BasicUser user = basicUsers.get(0);
                System.out.println("Basic user login successful: " + user.getEmail());
                return buildResponse(user.getBasicUserId(), user.getFirstName(),
                        user.getLastName(), user.getEmail(), UserType.BASIC.toString());
            }

            // 2. Try Pro User
            List<ProUser> proUsers = proUserService.findByEmailAndPassword(trimmedEmail, trimmedPassword);
            System.out.println("Pro users found: " + proUsers.size());
            if (!proUsers.isEmpty()) {
                ProUser user = proUsers.get(0);
                System.out.println("Pro user login successful: " + user.getEmail());
                return buildResponse(user.getProUserId(), user.getFirstName(),
                        user.getLastName(), user.getEmail(), UserType.PRO.toString());
            }

            // 3. Try Business User
            List<BusinessUser> businessUsers = businessUserService.findByEmailAndPassword(trimmedEmail, trimmedPassword);
            System.out.println("Business users found: " + businessUsers.size());
            if (!businessUsers.isEmpty()) {
                BusinessUser user = businessUsers.get(0);
                System.out.println("Business user login successful: " + user.getEmail());
                return buildResponse(user.getBusinessUserId(), user.getFirstName(),
                        user.getLastName(), user.getEmail(), UserType.BUSINESS.toString());
            }

            System.out.println("No user found with provided credentials");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid credentials - user not found");

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Server error during login: " + e.getMessage());
        }
    }

    private ResponseEntity<?> buildResponse(Long id, String firstName, String lastName,
                                            String email, String userType) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Login successful");
        response.put("role", userType);

        Map<String, Object> userData = new HashMap<>();
        userData.put("id", id);
        userData.put("firstName", firstName);
        userData.put("lastName", lastName);
        userData.put("email", email);
        userData.put("userType", userType);

        response.put("data", userData);

        return ResponseEntity.ok(response);
    }
}