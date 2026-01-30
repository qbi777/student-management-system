package com.edonhall.studentsystem.service.impl;

import com.edonhall.studentsystem.entity.StudentProfile;
import com.edonhall.studentsystem.repository.StudentProfileRepository;
import com.edonhall.studentsystem.service.StudentProfileService;
import org.springframework.stereotype.Service;

@Service
public class StudentProfileServiceImpl implements StudentProfileService {

    private final StudentProfileRepository profileRepository;

    public StudentProfileServiceImpl(StudentProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Override
    public StudentProfile createProfile(StudentProfile profile) {
        return profileRepository.save(profile);
    }
}
