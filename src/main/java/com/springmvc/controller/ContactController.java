package com.springmvc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.springmvc.model.User;
import com.springmvc.service.UserService;

@Controller
@RequestMapping("/second")
public class ContactController {

	@Autowired
	private UserService userService;

	@RequestMapping("/contact")
	public String shoeForm(Model model) {
		model.addAttribute("header", "This Is Patils Home Page");
		System.out.println("This is contact url : ");
		return "contact";
	}

//	@RequestMapping(path = "/processForm", method = RequestMethod.POST)
//	public String handlerForm(@RequestParam(name = "email", required = false) String userEmail,
//			@RequestParam("userName") String userName, @RequestParam("password") String password, Model model) {
//
////		System.out.println("Email id : " + userEmail);
////		System.out.println("Name : " + userName);
////		System.out.println("Password : " + password);
////		
////		model.addAttribute("email", userEmail);
////		model.addAttribute("username", userName);
////		model.addAttribute("password", password);
//
//		System.out.println("**************************************");
//
//		User user = new User();
//		user.setEmail(userEmail);
//		user.setUserName(userName);
//		user.setPassword(password);
//
//		System.out.println("User data printed by user object : " + user);
//
//		model.addAttribute("user", user);
//
//		return "success";
//	}

	@RequestMapping(path = "/processForm", method = RequestMethod.POST)
	public String handlerForm(@ModelAttribute User user1, Model model) {

		System.out.println("User data printed by user object : " + user1);

		if(user1.getEmail().isBlank()) {
			return "redirect:/second/contact";
		}
		 this.userService.createUser(user1);
		model.addAttribute("msg", "User inserted successfully...!!!");
		return "success";
	}

}
