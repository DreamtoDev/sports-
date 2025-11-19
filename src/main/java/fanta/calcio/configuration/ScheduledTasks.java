package fanta.calcio.configuration;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import fanta.calcio.entity.User;
import fanta.calcio.repository.UserRepository;

@Component
public class ScheduledTasks {

	private static final Logger log = LoggerFactory.getLogger(ScheduledTasks.class);

	private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
	
	@Autowired 
	private JavaMailSender javaMailSender;
	
	@Autowired
	UserRepository userRepository;
	
	@Value("${spring.mail.username}") 
	private String sender;

	@Scheduled(cron="0 0 15 ? * 3")
	public void sendMailReminder() {
		log.info("Lanciamo il cron delle mail {}", dateFormat.format(new Date()));
		
		List<User> utenti = userRepository.findAll();
		
		utenti.stream().forEach(elem -> sendSimpleMessage(elem.getEmail()));

	}
	
    public void sendSimpleMessage(String to) {

        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();
 
            mailMessage.setFrom(sender);
            mailMessage.setTo(to);
            mailMessage.setText("Ciao, ricorda di fare la formazione per questa giornata di campionato");
            mailMessage.setSubject("Fantacalcio - Formazioni");
 
            javaMailSender.send(mailMessage);
        }
        catch (Exception e) {
        	log.info("errore nell'invio delle mail "+ e);
        }
    	    }
}