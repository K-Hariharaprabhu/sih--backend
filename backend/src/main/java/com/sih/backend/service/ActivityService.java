package com.sih.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import com.sih.backend.model.User;
import com.sih.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import com.sih.backend.model.Activity;
import com.sih.backend.repository.ActivityRepository;

import java.util.List;

@Service
public class ActivityService {

    @Autowired
    private ActivityRepository repo;
    
    @Autowired
    private UserRepository userRepo;

    // Upload activity
    public Activity upload(Activity activity, Long userId) {

        User user = userRepo.findById(userId).orElse(null);

        // Check role
        if (user == null || !user.getRole().equals("STUDENT")) {
            throw new RuntimeException("Only STUDENT can upload activity");
        }

        return repo.save(activity);
    }

    // Get activities by student
    public List<Activity> getStudentActivities(Long studentId) {
        return repo.findByStudentId(studentId);
    }

    // Get pending activities (not verified by faculty)
    public List<Activity> getPendingActivities() {
        return repo.findByFacultyVerifiedFalse();
    }

    // Faculty verifies activity
    public Activity verify(Long id, Long userId) {

        User user = userRepo.findById(userId).orElse(null);

        if (user == null || !user.getRole().equals("FACULTY")) {
            throw new RuntimeException("Only FACULTY can verify");
        }

        Activity act = repo.findById(id).get();
        act.setFacultyVerified(true);

        return repo.save(act);
    }

    // Admin approves activity
    public Activity approve(Long id, Long userId) {

        User user = userRepo.findById(userId).orElse(null);

        if (user == null || !user.getRole().equals("ADMIN")) {
            throw new RuntimeException("Only ADMIN can approve");
        }

        Activity act = repo.findById(id).get();
        act.setAdminApproved(true);

        return repo.save(act);
    }
}