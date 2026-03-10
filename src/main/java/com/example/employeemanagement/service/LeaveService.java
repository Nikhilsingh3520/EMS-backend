package com.example.employeemanagement.service;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.entity.Leave;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.repository.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    // GET ALL leaves
    public List<Leave> getAllLeaves() {
        return leaveRepository.findAll();
    }

    // GET leaves by employee
    public List<Leave> getLeavesByEmployee(Long employeeId) {
        return leaveRepository.findByEmployeeId(employeeId);
    }

    // CREATE leave request
    public Leave createLeave(Leave leave) {
        // Ensure employee exists
        Employee emp = employeeRepository.findById(leave.getEmployee().getId())
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + leave.getEmployee().getId()));
        leave.setEmployee(emp);

        // Auto-calculate days if not provided
        if (leave.getDays() == null && leave.getFromDate() != null && leave.getToDate() != null) {
            long days = ChronoUnit.DAYS.between(leave.getFromDate(), leave.getToDate()) + 1;
            leave.setDays((int) days);
        }

        // Default status
        if (leave.getStatus() == null || leave.getStatus().isBlank()) {
            leave.setStatus("Pending");
        }

        return leaveRepository.save(leave);
    }

    // UPDATE leave status (Approve / Reject)
    public Leave updateLeaveStatus(Long id, String status) {
        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found with id: " + id));
        leave.setStatus(status);
        return leaveRepository.save(leave);
    }

    // DELETE leave
    public void deleteLeave(Long id) {
        if (!leaveRepository.existsById(id)) {
            throw new RuntimeException("Leave not found with id: " + id);
        }
        leaveRepository.deleteById(id);
    }
}
