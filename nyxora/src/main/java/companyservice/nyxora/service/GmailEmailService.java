package companyservice.nyxora.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GmailEmailService {

    private final JavaMailSender mailSender;

    // ✅ Existing verification email
    public void sendVerificationMail(String to, Long companyId) {

        String verifyLink = "http://localhost:8080/companies/verify/" + companyId;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Verify your company – Nyxora");
        message.setText(
                "Hello 👋\n\n" +
                        "Thanks for registering your company with Nyxora.\n\n" +
                        "Please verify your company by clicking the link below:\n" +
                        verifyLink + "\n\n" +
                        "If you did not request this, please ignore this email.\n\n" +
                        "Regards,\nNyxora Team"
        );

        mailSender.send(message);
    }

    // ✅ New confirmation email after successful approval
    public void sendApprovalConfirmationMail(String to, String companyName, String email, String registeredId) {

        String subject = "Company Approved – Nyxora";
        String text =
                "Hello 👋\n\n" +
                        "Congratulations! Your company has been successfully approved.\n\n" +
                        "Here are your company details:\n" +
                        "Company Name: " + companyName + "\n" +
                        "Email: " + email + "\n" +
                        "Registered ID: " + registeredId + "\n\n" +
                        "You can now share your company details as needed.\n\n" +
                        "Regards,\nNyxora Team";

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);

        mailSender.send(message);
    }
}
