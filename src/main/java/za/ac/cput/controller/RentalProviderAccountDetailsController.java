package za.ac.cput.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.domain.RentalProviderAccountDetails;
import za.ac.cput.domain.ProUser;
import za.ac.cput.domain.BusinessUser;
import za.ac.cput.service.IRentalProviderService;
import za.ac.cput.service.IProUserService;
import za.ac.cput.service.IBusinessUserService;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/rentalProvider")
public class RentalProviderAccountDetailsController {

    private final IRentalProviderService rentalProviderService;
    private final IProUserService proUserService;
    private final IBusinessUserService businessUserService;

    @Autowired
    public RentalProviderAccountDetailsController(IRentalProviderService rentalProviderService,
                                                  IProUserService proUserService,
                                                  IBusinessUserService businessUserService) {
        this.rentalProviderService = rentalProviderService;
        this.proUserService = proUserService;
        this.businessUserService = businessUserService;
    }

    @PostMapping("/create")
    public ResponseEntity<RentalProviderAccountDetails> create(@RequestBody RentalProviderAccountDetails account) {
        RentalProviderAccountDetails saved = rentalProviderService.create(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/read/{id}")
    public ResponseEntity<?> read(@PathVariable Long id) {
        RentalProviderAccountDetails account = rentalProviderService.read(id);
        if (account == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Account not found with ID: " + id);
        }
        return ResponseEntity.ok(account);
    }

    @PutMapping("/update")
    public ResponseEntity<RentalProviderAccountDetails> update(@RequestBody RentalProviderAccountDetails account) {
        RentalProviderAccountDetails updated = rentalProviderService.update(account);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        rentalProviderService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/findByProUser/{proUserId}")
    public ResponseEntity<List<RentalProviderAccountDetails>> findByProUser(@PathVariable Long proUserId) {
        ProUser proUser = proUserService.read(proUserId);
        if (proUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        List<RentalProviderAccountDetails> accounts = rentalProviderService.findByProUser(proUser);
        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/findByBusinessUser/{businessUserId}")
    public ResponseEntity<List<RentalProviderAccountDetails>> findByBusinessUser(@PathVariable Long businessUserId) {
        BusinessUser businessUser = businessUserService.read(businessUserId);
        if (businessUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        List<RentalProviderAccountDetails> accounts = rentalProviderService.findByBusinessUser(businessUser);
        return ResponseEntity.ok(accounts);
    }
}
