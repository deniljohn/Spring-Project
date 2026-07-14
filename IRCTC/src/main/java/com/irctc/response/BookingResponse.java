package com.irctc.response;

public class BookingResponse {

    private long bookingId;
    private String pnrNumber;
    private String passengerName;
    private int passengerAge;
    private String gender;
    private String coachType;
    private String boardingStation;
    private String destinationStation;
    private String bookinStatus;
    
    public String getPnrNumber() {
		return pnrNumber;
	}

	public void setPnrNumber(String pnrNumber) {
		this.pnrNumber = pnrNumber;
	}

	public String getBookinStatus() {
		return bookinStatus;
	}

	public void setBookinStatus(String bookinStatus) {
		this.bookinStatus = bookinStatus;
	}

    public long getBookingId() {
        return bookingId;
    }

    public void setBookingId(long l) {
        this.bookingId = l;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public int getPassengerAge() {
        return passengerAge;
    }

    public void setPassengerAge(int passengerAge) {
        this.passengerAge = passengerAge;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCoachType() {
        return coachType;
    }

    public void setCoachType(String coachType) {
        this.coachType = coachType;
    }

    public String getBoardingStation() {
        return boardingStation;
    }

    public void setBoardingStation(String boardingStation) {
        this.boardingStation = boardingStation;
    }

    public String getDestinationStation() {
        return destinationStation;
    }

    public void setDestinationStation(String destinationStation) {
        this.destinationStation = destinationStation;
    }
}