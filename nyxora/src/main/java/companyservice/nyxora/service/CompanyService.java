package companyservice.nyxora.service;

import companyservice.nyxora.dto.CompanyRequest;
import companyservice.nyxora.model.Company;
import companyservice.nyxora.model.CompanyStatus;
import companyservice.nyxora.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final GmailEmailService gmailEmailService;

    public Company registerCompany(CompanyRequest request) {

        Company company = new Company();
        company.setCompanyName(request.getCompanyName());
        company.setEmail(request.getEmail());
        company.setRegisteredId(request.getRegisteredId());
        company.setStatus(CompanyStatus.PENDING);

        Company savedCompany = companyRepository.save(company);

        // ✅ Send verification mail using SMTP
        gmailEmailService.sendVerificationMail(
                savedCompany.getEmail(),
                savedCompany.getId()
        );

        return savedCompany;
    }

    public Company verifyCompany(Long companyId) {
        // Fetch the company
        Company company = companyRepository.findById(companyId).orElse(null);
        if (company == null) {
            return null; // invalid ID
        }

        // Update the status
        company.setStatus(CompanyStatus.APPROVED);

        Company updatedCompany = companyRepository.save(company);

        gmailEmailService.sendApprovalConfirmationMail(
                updatedCompany.getEmail(),
                updatedCompany.getCompanyName(),
                updatedCompany.getEmail(),
                updatedCompany.getRegisteredId()
        );
        // Optionally, send a confirmation email

        return updatedCompany;
    }
}
