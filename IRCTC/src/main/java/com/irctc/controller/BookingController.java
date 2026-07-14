package com.irctc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.irctc.request.BookingRequest;
import com.irctc.request.PnrStatusRequest;
import com.irctc.response.BookingResponse;
import com.irctc.service.BookingService;

@RestController
@RequestMapping("/irctc/booking/")
public class BookingController 
{
     @Autowired
	BookingService bookingService;
     
     @PostMapping("/status")
     public BookingResponse doBooking(@RequestBody BookingRequest request)
     {
    	 return bookingService.createBooking(request);
     }
     
     @GetMapping("/pnr-status")
     public BookingResponse checkPnrStatus(@RequestBody PnrStatusRequest request) {
         return bookingService.checkPnrStatus(request);
     }
     
     @GetMapping("/getall")
     public List<BookingResponse> getAll(@RequestParam String userId, @RequestParam(defaultValue = "0") String pageNo,
    		 @RequestParam(defaultValue = "10") String pageSize){
    	 
    	 return bookingService.getAll(userId, pageNo, pageSize);
     }
}
