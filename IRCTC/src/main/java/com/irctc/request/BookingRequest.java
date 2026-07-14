package com.irctc.request;

public class BookingRequest 
{
	 private String passengerName;
	    private int passengerAge;
	    private String gender;
	    private String pnrNumber;
	    private String userName;
		
		private String coachType;     // Sleeper, 3A, 2A, 1A
	    private String boardingStation;
	    private String destinationStation;
	    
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
		public String getPnrNumber() {
			return pnrNumber;
		}
		public void setPnrNumber(String pnrNumber) {
			this.pnrNumber = pnrNumber;
		}
		public String getUserName() {
			return userName;
		}
		public void setUserName(String userName) {
			this.userName = userName;
		}
	    
	    
}
