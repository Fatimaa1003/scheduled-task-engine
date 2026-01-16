package com.scheduler.example.service;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.scheduler.example.entity.User;
import com.scheduler.example.repo.UserRepository;
@Slf4j
@Service
@RequiredArgsConstructor
public class BreakReminderSchedulerService {
	private final UserRepository userRepository;
	

	    private final JavaMailSender javaMailSender;

	 /*   public BreakReminderSchedulerService (JavaMailSender javaMailSender) {
	        this.javaMailSender = javaMailSender;
	    }*/

	    public void sendEmail(String to,String subject,String body) {
	    	log.info("sendEmail method got called" );

	        try {
	            MimeMessage message = javaMailSender.createMimeMessage();
	            MimeMessageHelper helper = new MimeMessageHelper(message,true);
	            helper.setTo(to);
	            helper.setSubject(subject);
	            helper.setText(body,true);
	            javaMailSender.send(message);
	        } catch (MessagingException e) {
	        	log.error("Failed to send email to {}: {}", to, e.getMessage(), e);
	        	           throw new RuntimeException("Failed to send email to " + to, e);
	        }

	    }
	   
	    @Scheduled(cron ="0 00 13 * * ? ")
	    public void teaBreak() {
	    	log.info("tea break reminder method from scheduler got called");
	    	 List<User>users=userRepository.findAll();
	    	 for(User user:users) {
	    		 sendEmail(user.getEmail(),"tea break reminder","It's 1:00 PM. Time for tea!");
	    	 }
	    }
	    @Scheduled(cron="0 30 13 * * ?")
	    public void lunchBreak() {
	    	log.info("lunch break reminder method from scheduler got called");
	    	List<User>users=userRepository.findAll();
	    	 for(User user:users) {
	    	sendEmail(user.getEmail(),"lunch break reminder","It's 1:30 PM. Time for lunch!");
	    }
	    }
	    @Scheduled(cron=" 0 35 13 * * ?")
	    public void relaxBreak() {
	    	log.info("relaxBreak reminder method from scheduler got called");
	    	List<User>users=userRepository.findAll();
	    	 for(User user:users) {
	    	sendEmail(user.getEmail(),"relax break reminder","It's 1:35 PM. Time for relax!");
	    }
	    }
	}

