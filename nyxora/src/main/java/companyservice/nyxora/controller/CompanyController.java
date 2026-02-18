package companyservice.nyxora.controller;

import companyservice.nyxora.dto.CompanyRequest;
import companyservice.nyxora.model.Company;
import companyservice.nyxora.service.CompanyService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.Map;
@RestController
@RequestMapping("/companies")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody CompanyRequest request) {

        Company company = companyService.registerCompany(request);

        return ResponseEntity.ok(
                Map.of(
                        "success", true,
                        "message", "Company registered successfully",
                        "data", company
                )
        );
    }

    @GetMapping("/verify/{companyId}")
    public ResponseEntity<?> verifyCompany(@PathVariable Long companyId) {
        Company verifiedCompany = companyService.verifyCompany(companyId);
        if (verifiedCompany == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of(
                            "success", false,
                            "message", "Invalid company ID"
                    ));
        }
        return ResponseEntity.ok(
                Map.of(
                        "success", true,
                        "message", "Company verified successfully",
                        "data", verifiedCompany
                )
        );
    }
}

