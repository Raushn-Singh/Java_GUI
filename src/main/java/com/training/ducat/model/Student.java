package com.training.ducat.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Student {

	private int ducatId;
	private String name;
	private char gender;
	private long mobileNo;
	private String email;
	private String password;
	private float marks;
	private double fee;
	private boolean isMember;
	private LocalDate registeredAt;
	private LocalDateTime joinedAt;
	
	public Student() {
		super();
	}	
	public Student(int ducatId, String name, char gender, long mobileNo, String email, String password, float marks,
			double fee, boolean isMember, LocalDate registeredAt) {
		super();
		this.ducatId = ducatId;
		this.name = name;
		this.gender = gender;
		this.mobileNo = mobileNo;
		this.email = email;
		this.password = password;
		this.marks = marks;
		this.fee = fee;
		this.isMember = isMember;
		this.registeredAt = registeredAt;
	}


	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getDucatId() {
		return ducatId;
	}
	public void setDucatId(int ducatId) {
		this.ducatId = ducatId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public char getGender() {
		return gender;
	}
	public void setGender(char gender) {
		this.gender = gender;
	}
	public long getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}
	public float getMarks() {
		return marks;
	}
	public void setMarks(float marks) {
		this.marks = marks;
	}
	public double getFee() {
		return fee;
	}
	public void setFee(double fee) {
		this.fee = fee;
	}
	public boolean isMember() {
		return isMember;
	}
	public void setMember(boolean isMember) {
		this.isMember = isMember;
	}
	public LocalDate getRegisteredAt() {
		return registeredAt;
	}
	public void setRegisteredAt(LocalDate registeredAt) {
		this.registeredAt = registeredAt;
	}
	public LocalDateTime getJoinedAt() {
		return joinedAt;
	}
	public void setJoinedAt(LocalDateTime joinedAt) {
		this.joinedAt = joinedAt;
	}
	@Override
	public String toString() {
		return "Student [ducatId=" + ducatId + ", name=" + name + ", gender=" + gender + ", mobileNo=" + mobileNo
				+ ", email=" + email + ", password=" + password + ", marks=" + marks + ", fee=" + fee + ", isMember="
				+ isMember + ", registeredAt=" + registeredAt + ", joinedAt=" + joinedAt + "]";
	}

  
}
