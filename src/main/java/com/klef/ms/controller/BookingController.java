package com.klef.ms.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class BookingController 
{
	  @GetMapping("/") 
	   public String home()
	   {
	     return "Booking service project";
	   }   
	   
	   

}
