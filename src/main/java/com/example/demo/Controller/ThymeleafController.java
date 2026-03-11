package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThymeleafController {

	//Thymeleaf html 
	
	@RequestMapping("/home")
	
    public String Welocme(Model model) {
	
	model.addAttribute("message" , "Stutzen login ");
	
	model.addAttribute("color","Green");
	
	return "Thymeleaf";
		
}
		//Requestparams
		
//		public String home(@RequestParam String color, Model modelpage) {
//	
//		modelpage.addAttribute("message", "Requestparams");
//		
//		modelpage.addAttribute("color", "red");
//		
//		return "Thymeleaf";
//	}
	
	//pathvariable
	
//	@RequestMapping("/home/{color}")
//	
//	public String Path(@PathVariable String color , Model model) {
//		
//		model.addAttribute("message", "Pathvariables");
//		
//		model.addAttribute("color", color);
//		
//		return "Thymeleaf";
//		
//	}
	
	
}
