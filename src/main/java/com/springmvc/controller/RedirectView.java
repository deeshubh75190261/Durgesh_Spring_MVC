package com.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/third")
public class RedirectView {

	@RequestMapping("/one")
	public String one() {

		System.out.println("This is one handler : ");

		return "redirect:/third/two";
	}

	@RequestMapping("/third")
	public org.springframework.web.servlet.view.RedirectView third() {
		System.out.println("This is third handler : ");

		org.springframework.web.servlet.view.RedirectView redirectView = new org.springframework.web.servlet.view.RedirectView();
		redirectView.setUrl("two");
		return redirectView;
	}

	@RequestMapping("/two")
	public String two() {

		System.out.println("This is two handler : ");

		return "contact";
	}
}
