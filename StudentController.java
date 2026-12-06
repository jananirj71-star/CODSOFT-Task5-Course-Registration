package com.mentorconnect.backend.controller;

import com.mentorconnect.backend.dto.request.UpdateStudentProfileRequest;
import com.mentorconnect.backend.dto.response.ApiResponse;
import com.mentorconnect.backend.dto.response.MentorResponse;
import com.mentorconnect.backend.dto.response.StudentResponse;
import com.mentorconnect.backend.security.AuthPrincipal;
import com.mentorconnect.backend.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** All endpoints here require a valid STUDENT JWT (see SecurityConfig). */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/me")
    public ApiResponse<StudentResponse> getMyProfile(@AuthenticationPrincipal AuthPrincipal me) {
        return ApiResponse.success("Profile fetched.", studentService.getProfile(me.getId()));
    }

    @PutMapping("/me")
    public ApiResponse<StudentResponse> updateMyProfile(@AuthenticationPrincipal AuthPrincipal me,
                                                          @Valid @RequestBody UpdateStudentProfileRequest req) {
        return ApiResponse.success("Profile updated successfully!", studentService.updateProfile(me.getId(), req));
    }

    /** Search Mentors + Filter by Skills (keyword matches name, skills, or organization). */
    @GetMapping("/mentors")
    public ApiResponse<List<MentorResponse>> searchMentors(@RequestParam(required = false) String keyword) {
        return ApiResponse.success("Mentors fetched.", studentService.searchMentors(keyword));
    }

    @GetMapping("/mentors/{mentorId}")
    public ApiResponse<MentorResponse> viewMentorProfile(@PathVariable Long mentorId) {
        return ApiResponse.success("Mentor profile fetched.", studentService.viewMentorProfile(mentorId));
    }
}
