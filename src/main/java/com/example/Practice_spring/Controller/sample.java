package com.example.Practice_spring.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class sample {

	@RequestMapping(value = "/sample",method = RequestMethod.GET)
	public String index() {
		return "sample";
	}

	@RequestMapping(value = "/req")
		public ModelAndView respons(@RequestParam("firstname") String first,@RequestParam("lastname") String last){
			ModelAndView mod = new ModelAndView();
			mod.setViewName("sample");
			mod.addObject("res","fullname" + first + " " + last );

			return mod;
		}
}

