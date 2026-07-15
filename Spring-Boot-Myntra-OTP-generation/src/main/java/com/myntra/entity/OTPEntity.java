package com.myntra.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="myntra_otp")
public class OTPEntity 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;
  private int otp;
  private String status;
  private String name;
  private String mobile;
  
  public String getName() {
	return name;
}
  public void setName(String name) {
	this.name = name;
  }
  public String getMobile() {
	return mobile;
  }
  public void setMobile(String mobile) {
	this.mobile = mobile;
  }
  public int getId() {
	return id;
}
  public void setId(int id) {
	this.id = id;
  }
  public int getOtp() {
	return otp;
  }
  public void setOtp(int otp) {
	this.otp = otp;
  }
  public String getStatus() {
	return status;
  }
  public void setStatus(String status) {
	this.status = status;
  }
 
  
}
