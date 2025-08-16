package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;

@Controller
public class HomeController {
	@RequestMapping("home")
	public String home() {
		//System.out.println("Hello");
		//return "home.jsp";	// when prefix not set
		return "home";		// when prefix set as .jsp in application.properties
		
	}
	
	@RequestMapping("welcome")
	public String welcome(HttpServletRequest req) {
		String name  = req.getParameter("name");
		System.out.println("Welcome "+name);
		HttpSession session = req.getSession();
		session.setAttribute("name", name);
		//req.setAttribute("name", name);
		return "welcome";
	}
	
	@RequestMapping("hello")
	public String hello(String name, HttpSession session) {
		System.out.println("Welcome "+name);
		session.setAttribute("name", name);
		//req.setAttribute("name", name);
		return "welcome";
	}
	
	@RequestMapping("view")
	public ModelAndView view(String name) {
		ModelAndView mv = new ModelAndView();
		mv.addObject("name", name);
		mv.setViewName("welcome");
		return mv;
	}
	
	@RequestMapping("display")
	public ModelAndView display(Alien alien) {
		ModelAndView mv = new ModelAndView();
		mv.addObject("alien", alien);
		mv.setViewName("display");
		return mv;
	}
}
