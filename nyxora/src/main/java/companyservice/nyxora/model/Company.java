package companyservice.nyxora.model;
import jakarta.persistence.*;
import lombok.*;



@Entity
@Table(name = "companies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;
    private String email;
    private String registeredId;
    @Enumerated(EnumType.STRING)
    private CompanyStatus status = CompanyStatus.PENDING;      // PENDING / APPROVED / REJECTED
}



