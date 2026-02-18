package companyservice.nyxora.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompanyRequest {
    private String companyName;
    private String email;
    private String registeredId;
}
