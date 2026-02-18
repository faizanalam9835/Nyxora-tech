package companyservice.nyxora.repository;

import companyservice.nyxora.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CompanyRepository extends JpaRepository<Company, Long> {
}
