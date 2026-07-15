package com.myntra.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myntra.request.OTPRequest;
import com.myntra.request.OTPResponse;
import com.myntra.service.OTPService;

@RestController  //combination of @Controller + @ResponseBody
@RequestMapping("otp")
public class OTPController 
{
	@Autowired 
     OTPService otpService;
	
	
	@PostMapping("/generate")
	public OTPResponse generateOTP(@RequestBody OTPRequest request)//Whatever data sending from client will be initialized here
	{ 
		String name = request.getName();
		String mobile = request.getMobile();
		OTPResponse otpResponse = otpService.saveOTP(name, mobile);
		return otpResponse;
	}
}
