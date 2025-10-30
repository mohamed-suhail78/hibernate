package com.hibernatesample.onetoone;



	import jakarta.persistence.*;

	@Entity
	@Table(name="address")
	public class Address {
		@Id
		@GeneratedValue(strategy=GenerationType.AUTO)
		private  int addrId;
		private String address,city,state,country;
		private  String pinCode;
		@OneToOne(targetEntity=Employee.class)
		private Employee employee;
		
		public int getAddrId() {
			return addrId;
		}
		public void setAddrId(int addrId) {
			this.addrId = addrId;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public String getCity() {
			return city;
		}
		public void setCity(String city) {
			this.city = city;
		}
		public String getState() {
			return state;
		}
		public void setState(String state) {
			this.state = state;
		}
		public String getCountry() {
			return country;
		}
		public void setCountry(String country) {
			this.country = country;
		}
		public String getPinCode() {
			return pinCode;
		}
		public void setPinCode(String pinCode) {
			this.pinCode = pinCode;
		}
		public Employee getEmployee() {
			return employee;
		}
		public void setEmployee(Employee employee) {
			this.employee = employee;
		}

	}

