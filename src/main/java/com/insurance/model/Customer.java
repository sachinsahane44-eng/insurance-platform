package com.insurance.model;

import java.time.LocalDate;
import java.util.Objects;

public class Customer {
    private Long customerId;
    private String customerName;
    private int age;
    private String gender;
    private String city;
    private String state;
    private String email;
    private String mobileNumber;
    private LocalDate registrationDate;
    private boolean active;

    public Customer() {
    }

    public Customer(Long customerId, String customerName, int age, String gender, String city,
                    String state, String email, String mobileNumber, LocalDate registrationDate,
                    boolean active) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.age = age;
        this.gender = gender;
        this.city = city;
        this.state = state;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.registrationDate = registrationDate;
        this.active = active;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        if (this.customerId != null && !Objects.equals(this.customerId, customerId)) {
            throw new IllegalStateException("customerId cannot be changed after initialization");
        }
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Customer{customerId=" + customerId + ", customerName='" + customerName
                + "', age=" + age + ", gender='" + gender + "', city='" + city
                + "', state='" + state + "', email='" + email + "', mobileNumber='"
                + mobileNumber + "', registrationDate=" + registrationDate + ", active="
                + active + '}';
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Customer customer = (Customer) other;
        return customerId != null && Objects.equals(customerId, customer.customerId);
    }

    @Override
    public int hashCode() {
        return Customer.class.hashCode();
    }
}
