package com.prasad.FirstRestApi.model;

public class Doctor {
    private int doctorId;
    private String specialization;
    private String degree;
    private int experience;

    public Doctor(int doctorId, String specialization, String degree, int experience) {
        this.doctorId = doctorId;
        this.specialization = specialization;
        this.degree = degree;
        this.experience = experience;

    }
    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }
}



