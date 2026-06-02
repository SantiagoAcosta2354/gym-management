package com.gym.gymmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.gym.gymmanagement.repository.AppUserRepository;
import com.gym.gymmanagement.repository.AttendanceRepository;
import com.gym.gymmanagement.repository.ExerciseRepository;
import com.gym.gymmanagement.repository.MemberRepository;
import com.gym.gymmanagement.repository.MembershipPlanRepository;
import com.gym.gymmanagement.repository.MembershipRepository;
import com.gym.gymmanagement.repository.PaymentRepository;
import com.gym.gymmanagement.repository.RoutineExerciseRepository;
import com.gym.gymmanagement.repository.TrainerRepository;
import com.gym.gymmanagement.repository.WorkoutRoutineRepository;

@Controller
public class DashboardController {

    private final MemberRepository memberRepository;
    private final MembershipPlanRepository planRepository;
    private final MembershipRepository membershipRepository;
    private final PaymentRepository paymentRepository;
    private final TrainerRepository trainerRepository;
    private final WorkoutRoutineRepository routineRepository;
    private final AttendanceRepository attendanceRepository;
    private final ExerciseRepository exerciseRepository;
    private final RoutineExerciseRepository routineExerciseRepository;
    private final AppUserRepository appUserRepository;

    public DashboardController(
            MemberRepository memberRepository,
            MembershipPlanRepository planRepository,
            MembershipRepository membershipRepository,
            PaymentRepository paymentRepository,
            TrainerRepository trainerRepository,
            WorkoutRoutineRepository routineRepository,
            AttendanceRepository attendanceRepository,
            ExerciseRepository exerciseRepository,
            RoutineExerciseRepository routineExerciseRepository,
            AppUserRepository appUserRepository) {
        this.memberRepository = memberRepository;
        this.planRepository = planRepository;
        this.membershipRepository = membershipRepository;
        this.paymentRepository = paymentRepository;
        this.trainerRepository = trainerRepository;
        this.routineRepository = routineRepository;
        this.attendanceRepository = attendanceRepository;
        this.exerciseRepository = exerciseRepository;
        this.routineExerciseRepository = routineExerciseRepository;
        this.appUserRepository = appUserRepository;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalMembers", memberRepository.count());
        model.addAttribute("totalPlans", planRepository.count());
        model.addAttribute("totalMemberships", membershipRepository.count());
        model.addAttribute("totalPayments", paymentRepository.count());
        model.addAttribute("totalTrainers", trainerRepository.count());
        model.addAttribute("totalRoutines", routineRepository.count());
        model.addAttribute("totalAttendances", attendanceRepository.count());
        model.addAttribute("totalExercises", exerciseRepository.count());
        model.addAttribute("totalRoutineExercises", routineExerciseRepository.count());
        model.addAttribute("totalUsers", appUserRepository.count());
        return "dashboard";
    }
}
