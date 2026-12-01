package com.example.GEmailReceiver.Controller;


import java.net.http.HttpHeaders;
import java.util.List;
import org.springframework.http.MediaType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.client.RestClient;

import com.example.GEmailReceiver.Entity.Email;
import com.example.GEmailReceiver.Entity.EmailRequests;
import com.example.GEmailReceiver.Service.GEmailReceiverService;

@Controller
public class GEmailReceiverController {

	@Autowired
	private GEmailReceiverService gEmailReceiverService;
	
	private RestClient restClient;
	
	public GEmailReceiverController() {
		this.restClient = RestClient.create(); 
		// create a HTTP Client, so EmailReciever can talk to (send HTTP Request) Email Sender
	}
	
	
	@GetMapping("/")
	public String inbox(Model model) {
		List<Email> emailsList = gEmailReceiverService.getEmails();
	    List<Email> sentEmailsList = gEmailReceiverService.getSentEmails();
	    
		model.addAttribute("emailsList", emailsList);
		model.addAttribute("sentEmailsList", sentEmailsList);
		return "inbox";
	}
	
	@PostMapping("/sendmail")
	public String sendMail(@ModelAttribute EmailRequests emailRequests, Model model) {
		
		try {
			String url = "http://localhost:8080/sendmail";
		
			ResponseEntity<String> response = restClient.post()
					.uri(url)
					.contentType(MediaType.APPLICATION_JSON)
					.body(emailRequests)
					.retrieve()
					.toEntity(String.class);
			
			if (response.getStatusCode() == HttpStatus.OK) {
				model.addAttribute("success", "Email sent successfully");
			} else {
				model.addAttribute("failed", "Failed to send the email");
			}
				
			
		} catch (Exception e) {
			model.addAttribute("ErrorMessage", "Process Failed with the message " + e.getMessage());
		}
		
		model.addAttribute("emailsList", gEmailReceiverService.getEmails());
		model.addAttribute("sentEmailsList", gEmailReceiverService.getSentEmails());
		
		return "inbox";
	}
}
