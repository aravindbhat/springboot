package com.aravind.cruddemo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;

@Entity
@Table(name="person")
public class Person {
    @Id
    private int pId;
    private String fullName;
    private String fatherName;
    private String motherName;
    private String gender;
    private long phoneNumber;
    private Timestamp birthDate;
    private Timestamp created_at;
    private Timestamp lastUpdated_at;
    //private String clan;


    public Person() {}

    public Person(int pId, String fullName, String fatherName, String motherName, String gender, long phoneNumber, Timestamp birthDate, Timestamp created_at, Timestamp lastUpdated_at) {
        this.pId = pId;
        this.fullName = fullName;
        this.fatherName = fatherName;
        this.motherName = motherName;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.birthDate = birthDate;
        this.created_at = created_at;
        this.lastUpdated_at = lastUpdated_at;
    }

    public int getpId() {
        return pId;
    }

    public Timestamp getLastUpdated_at() {
        return lastUpdated_at;
    }

    public Timestamp getCreated_at() {
        return created_at;
    }



    public long getPhoneNumber() {
        return phoneNumber;
    }

    public String getGender() {
        return gender;
    }

    public String getMotherName() {
        return motherName;
    }

    public String getFatherName() {
        return fatherName;
    }

    public String getFullName() {
        return fullName;
    }

    public Timestamp getBirthDate() {
        return birthDate;
    }

    public void setpId(int pId) {
        this.pId = pId;
    }

    public void setLastUpdated_at(Timestamp lastUpdated_at) {
        this.lastUpdated_at = lastUpdated_at;
    }

    public void setCreated_at(Timestamp created_at) {
        this.created_at = created_at;
    }



    public void setBirthDate(Timestamp birthDate) {
        this.birthDate = birthDate;
    }

    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    @Override
    public String toString() {
        return "Person{" +
                "pId=" + pId +
                ", fullName='" + fullName + '\'' +
                ", fatherName='" + fatherName + '\'' +
                ", motherName='" + motherName + '\'' +
                ", gender='" + gender + '\'' +
                ", phoneNumber=" + phoneNumber +
                ", birthDate=" + birthDate +
                ", created_at=" + created_at +
                ", lastUpdated_at=" + lastUpdated_at +
                '}';
    }
}
