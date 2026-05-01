package com.example.springbootlab6.Service;

import com.example.springbootlab6.Model.Assignment;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class AssignmentService {
    private final ArrayList<Assignment> assignments = new ArrayList<>();

    public ArrayList<Assignment> getAssignments() { return assignments; }

    public void addAssignment(Assignment assignment) { assignments.add(assignment); }

    public boolean updateAssignment(String id, Assignment assignment) {
        for (int i = 0; i < assignments.size(); i++) {
            if (assignments.get(i).getId().equals(id)) {
                assignments.set(i, assignment);
                return true;
            }
        }
        return false;
    }

    public boolean deleteAssignment(String id) {
        for (int i = 0; i < assignments.size(); i++) {
            if (assignments.get(i).getId().equals(id)) {
                assignments.remove(i);
                return true;
            }
        }
        return false;
    }
    public ArrayList<Assignment> getOverdue() {
        ArrayList<Assignment> overdue = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        for (Assignment a : assignments) {
            if (a.getDueDate().isBefore(now)) overdue.add(a);
        }
        return overdue;
    }

    public double getAvgMarks(String courseId) {
        double sum = 0;
        int count = 0;
        for (Assignment a : assignments) {
            if (a.getCourseId().equals(courseId)) {
                sum += a.getMarks();
                count++;
            }
        }
        return count == 0 ? 0 : sum / count;
    }
    public ArrayList<Assignment> getBetween(LocalDateTime start, LocalDateTime end) {
        ArrayList<Assignment> result = new ArrayList<>();
        for (Assignment a : assignments) {
            if (a.getDueDate().isAfter(start) && a.getDueDate().isBefore(end)) {
                result.add(a);
            }
        }
        return result;
    }
    public ArrayList<Assignment> getClose() {
        ArrayList<Assignment> close = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        for (Assignment a : assignments) {
            //now.plus(3) means the after 3 hours of now time
            if (a.getDueDate().isAfter(now) && a.getDueDate().isBefore(now.plusHours(3))) {
                close.add(a);
            }
        }
        return close;
    }
}