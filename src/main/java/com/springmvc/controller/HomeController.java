package com.springmvc.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/first")
public class HomeController {

	@RequestMapping(path = "/home", method = RequestMethod.GET)
	public String home(Model model) {

		System.out.println("This is home url : ");
		model.addAttribute("name", "Deepak Patil");
		model.addAttribute("mobile", 862606751);

		List<String> friends = new ArrayList<String>();
		friends.add("Suhas Patil");
		friends.add("Akash Bhate");
		friends.add("Sushant Patil");
		friends.add("Laxman Patil");

		model.addAttribute("friends", friends);
		// This is the page name
		return "index";
	}

	@RequestMapping("/about")
	public String about() {

		System.out.println("THis is about url : ");
		return "about";
	}

	@RequestMapping("/help")
	public ModelAndView help() {
		System.out.println("This is help url : ");

		ModelAndView modelAndView = new ModelAndView();

		modelAndView.addObject("name", "Deepak patil");
		modelAndView.addObject("mobile", 456148312);
		modelAndView.setViewName("help");

		LocalDateTime nowDate = LocalDateTime.now();
		modelAndView.addObject("date", nowDate);

		List<String> friends = new ArrayList<String>();
		friends.add("Suhas Patil");
		friends.add("Akash Bhate");
		friends.add("Sushant Patil");
		friends.add("Laxman Patil");
		friends.add("Pravin Sawant");
		modelAndView.addObject("friends", friends);

		return modelAndView;
	}
}
