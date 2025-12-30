package zakari.avis.service;

import lombok.AllArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import zakari.avis.entity.Validation;

@AllArgsConstructor
@Service
public class NotificationService {
    JavaMailSender javaMailSender;

    public void envoyerMail(Validation validation){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setSubject("Confirmation de votre inscription");
        message.setFrom("zak@gmail.com");
        message.setTo(validation.getUtilisateur().getEmail());
        message.setSubject("votre code de validation");

        String text = String.format("bonjour %s , votre code d'activation est %s; A bientôt"
                ,validation.getUtilisateur().getNom()
                ,validation.getCode()
                );
        message.setText(text);
        javaMailSender.send(message);

    }
}
