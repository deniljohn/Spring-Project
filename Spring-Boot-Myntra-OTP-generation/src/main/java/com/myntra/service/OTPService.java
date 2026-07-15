package com.myntra.service;

import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myntra.entity.OTPEntity;
import com.myntra.repository.OTPRepository;
import com.myntra.request.OTPResponse;

@Service
public class OTPService 
{
	@Autowired
   OTPRepository otpRepository;
	
	public OTPResponse saveOTP(String mobile,String name)
	{
		OTPEntity entity = new OTPEntity();
		entity.setOtp(generateOTP());
		entity.setStatus("Active");
		entity.setName(name);
		entity.setMobile(mobile);
		OTPEntity response = otpRepository.save(entity);
		if(response.getId() > 0)
		{
			System.out.println("OTP Saved Successfully");
		}
		else
		{
			System.out.println("Unable to save otp");
		}
		
		//OTP Response
		OTPResponse otpResponse = new OTPResponse();
		otpResponse.setOtp(response.getOtp());
		otpResponse.setStatus(response.getStatus());
		otpResponse.setValid("5 minutes");
		return otpResponse;
	}
	
	public int generateOTP()
	{
		SecureRandom random = new SecureRandom();
        int otp = 100000 + random.nextInt(900000);
        System.out.println("Generated OTP : "+otp);
        return otp;
	}
}
