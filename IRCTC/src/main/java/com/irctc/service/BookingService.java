package com.irctc.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.irctc.entity.BookingEntity;
import com.irctc.entity.PaymentEntity;
import com.irctc.exception.InsufficientBalanceException;
import com.irctc.repository.BookingRepository;
import com.irctc.repository.PaymentRepository;
import com.irctc.request.BookingRequest;
import com.irctc.request.PnrStatusRequest;
import com.irctc.response.BookingResponse;

import jakarta.transaction.Transactional;

@Service
public class BookingService 
{
	@Autowired
	BookingRepository bookingRepository;
	
	@Autowired
	PaymentRepository paymentRepository;
	@Transactional
    public BookingResponse createBooking(BookingRequest request)
    {
    	BookingEntity bookingEntity = new BookingEntity();
    	bookingEntity.setPassengerName(request.getPassengerName());
    	bookingEntity.setPassengerAge(request.getPassengerAge());
    	bookingEntity.setBoardingStation(request.getBoardingStation());
    	bookingEntity.setDestinationStation(request.getDestinationStation());
    	bookingEntity.setCoachType(request.getCoachType());
    	bookingEntity.setGender(request.getGender());
    	bookingEntity.setUserName(request.getUserName());
    	bookingEntity.setBookingStatus("Booking_INIT");
    	//it will just put booking data then initiate the payment
    	
    	String pnr = generatePnr();
    	
    	//create a booking record. - 1st query
    	bookingEntity = bookingRepository.save(bookingEntity);
    	 
    	//init the payment
    	PaymentEntity paymentEntity = new PaymentEntity();
    	paymentEntity.setAmount(1370);
    	paymentEntity.setTransactionId("TNX524262");
    	paymentEntity.setBookingId(bookingEntity.getBookingId());
    	paymentEntity.setPaymentMode("UPI");
    	paymentEntity.setPaymentStatus("Success");
    	paymentEntity.setPnrNumber(pnr);
    	
    	try {
			String statusFromPG = null;
			paymentEntity.setPaymentStatus(statusFromPG.concat("text.."));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			throw new InsufficientBalanceException("User does not have enought balance to book ticket"); 
		}
    	
    	//2nd query
    	PaymentEntity paymentEntityResponse = paymentRepository.save(paymentEntity);
    	
    	BookingResponse resp = null;
    	
    	if(paymentEntityResponse.getPaymentId() > 0)
    	{
    		bookingEntity.setPnrNumber(pnr);
    	
    		//Update a booking response - 3rd query
    		BookingEntity bookingEntityUpdated = bookingRepository.save(bookingEntity);
    	
        resp = new BookingResponse();

    	resp.setBookingId(bookingEntity.getBookingId());
    	resp.setPnrNumber(bookingEntityUpdated.getPnrNumber());
    	resp.setPassengerName(bookingEntityUpdated.getPassengerName());
    	resp.setPassengerAge(bookingEntityUpdated.getPassengerAge());
    	resp.setGender(bookingEntityUpdated.getGender());
    	resp.setCoachType(bookingEntityUpdated.getCoachType());
    	resp.setBookinStatus("Booked");
    	resp.setBoardingStation(bookingEntityUpdated.getBoardingStation());
    	resp.setDestinationStation(bookingEntityUpdated.getDestinationStation());
       }
    	return resp;
    	
    }
    public BookingResponse checkPnrStatus(PnrStatusRequest request) {

        BookingEntity booking = bookingRepository.findByPnrNumber(request.getPnrNumber());

        if (booking == null) {
            return null;
        }

        BookingResponse response = new BookingResponse();

        response.setBookingId(booking.getBookingId());
        response.setPnrNumber(booking.getPnrNumber());
        response.setPassengerName(booking.getPassengerName());
        response.setPassengerAge(booking.getPassengerAge());
        response.setGender(booking.getGender());
        response.setCoachType(booking.getCoachType());
        response.setBookinStatus("Booked");
        response.setBoardingStation(booking.getBoardingStation());
        response.setDestinationStation(booking.getDestinationStation());

        return response;
    }
    
    private String generatePnr() 
    {
        long pnr = 1000000000L + (long) (Math.random() * 9000000000L);
        return String.valueOf(pnr);
    }
    
    
    public List<BookingResponse> getAll(String userId,String pageNo,String pageSize){
    	Pageable pageable=PageRequest.of(Integer.parseInt(pageNo), Integer.parseInt(pageSize));
    	//Pagenation
    	List<BookingEntity> bookingEntities=bookingRepository.findByUserName(userId, pageable);
    	List<BookingResponse> bookingResponses=new ArrayList<BookingResponse>();
    	
    	for(BookingEntity bookingEntity:bookingEntities)
    	{
    		BookingResponse ticketResponse = new BookingResponse();

			ticketResponse.setBookingId(bookingEntity.getBookingId());
			ticketResponse.setPnrNumber(bookingEntity.getPnrNumber());
			ticketResponse.setBookinStatus("CONFIRMED"); // Or WAITING, RAC, etc.
			ticketResponse.setPassengerName(bookingEntity.getPassengerName());
			ticketResponse.setGender(bookingEntity.getGender());
			ticketResponse.setBoardingStation(bookingEntity.getBoardingStation());
			ticketResponse.setDestinationStation(bookingEntity.getDestinationStation());
			ticketResponse.setCoachType("B2");
		bookingResponses.add(ticketResponse); 
    	
    	}    	
    	return bookingResponses;
    }
}
