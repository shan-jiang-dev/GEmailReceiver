package com.example.GEmailReceiver.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.example.GEmailReceiver.Entity.Email;
import com.example.GEmailReceiver.Service.GEmailReceiverService;

@Controller
public class GEmailReceiverController {

	@Autowired
	private GEmailReceiverService gEmailReceiverService;
	
	@GetMapping("/")
	public String inbox(Model model) {
		List<Email> emailsList = gEmailReceiverService.getEmails();
		model.addAttribute("emailsList", emailsList);
		return "inbox";
	}
}
