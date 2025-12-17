package com.prasad.FirstRestApi.services;

import com.prasad.FirstRestApi.model.Nurse;
import com.prasad.FirstRestApi.repository.NurseRepository;

import java.util.ArrayList;
import java.util.List;

public class NurseService {
    NurseRepository nurseRepository = new NurseRepository();

    public String addNurse(Nurse nurse) {
        if (nurse.getNurseId() < 0) {
            throw new IllegalArgumentException("Nurse ID invalid");
        }
        if (nurse.getName() == null) {
            throw new IllegalArgumentException("Name is Null");
        }
        String ans = nurseRepository.addNurse(nurse);
        return ans;
    }

    public List<Nurse> getAllNurses() {
        return nurseRepository.getAllNurses();
    }

    public List<Nurse> getAllNurseWithQualification() {
        List<Nurse> qualifiedNurses = new ArrayList<>();

        for (Nurse nurse : nurseRepository.getAllNurses()) {
            if (nurse.getQualification() != null && !nurse.getQualification().isEmpty()) {
                qualifiedNurses.add(nurse);
            }
        }
        return qualifiedNurses;
    }
}