package com.example.demo.Service;

import com.example.demo.Model.Assignment;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;

@Service
public class AssignmentService {

    ArrayList<Assignment> assignments = new ArrayList<>();

    public ArrayList<Assignment> getAssignments() {
        return assignments;
    }

    public String addAssignment(Assignment assignment) {
        for (Assignment a : assignments) {
            if (a.getId().equals(assignment.getId()))
                return "Assignment ID already exists.";
        }
        assignment.setClosed(false);
        assignments.add(assignment);

        return "Assignment added successfully.";
    }

    public String updateAssignment(String id, Assignment assignment) {
        for (int i = 0; i < assignments.size(); i++) {
            if (assignments.get(i).getId().equals(id)) {

                if (assignments.get(i).isClosed())
                    return "Assignment is closed.";

                assignment.setId(id);
                assignment.setClosed(false);

                assignments.set(i, assignment);

                return "Assignment updated successfully.";
            }
        }
        return "Assignment not found.";
    }

    public String deleteAssignment(String id) {
        for (Assignment a : assignments)
            if (a.getId().equals(id)) {
               if(!a.isClosed())
                   return "Assignment not yet closed, cannot delete it.";
               assignments.remove(a);
                return "Assignment deleted successfully.";
            }
        return "Assignment not found.";
    }

    public String enableExtension(String id) {
        for (Assignment a : assignments) {
            if (a.getId().equals(id)) {
                if (a.isClosed())
                    return "Assignment is closed.";

                if (a.getDueDate().isBefore(LocalDate.now()))
                    return "Assignment deadline has passed.";

                if (a.isExtensionAllowed())
                    return "Extension is already enabled.";

                a.setExtensionAllowed(true);
                return "Extension enabled successfully.";
            }
        }
        return "Assignment not found.";
    }
    public String disableExtension(String id) {
        for (Assignment a : assignments) {
            if (a.getId().equals(id)) {

                if (a.isClosed())
                    return "Assignment is closed.";

                if (!a.isExtensionAllowed())
                    return "Extension is already disabled.";

                a.setExtensionAllowed(false);
                return "Extension disabled successfully.";
            }
        }
        return "Assignment not found.";
    }
    public String increaseExtensionDays(String id, int days) {
        if (days <= 0 || days > 7)
            return "Invalid number of days.";
        for (Assignment a : assignments) {
            if (a.getId().equals(id)) {

                if (a.isClosed())
                    return "Assignment is closed.";

                if (!a.isExtensionAllowed())
                    return "Extension is not allowed.";

                if (a.getDueDate().isBefore(LocalDate.now()))
                    return "Assignment deadline has passed.";

                if (a.getMaxExtensionDays() + days > 7)
                    return "Maximum extension is 7 days.";

                a.setMaxExtensionDays(
                        a.getMaxExtensionDays() + days);

                return "Extension days increased successfully.";
            }
        }
        return "Assignment not found.";
    }

    public String calculateRemainingDays(String id) {
        for (Assignment a : assignments) {
            if (a.getId().equals(id)) {
                if (a.isClosed())
                    return "Assignment is closed.";

                long days = ChronoUnit.DAYS.between(
                        LocalDate.now(), a.getDueDate());

                if (days < 0)
                    return "Assignment deadline has passed.";

                if (days == 0)
                    return "Assignment is due today.";

                if (days <= 3)
                    return "Urgent assignment! Remaining days: " + days;

                return "Remaining days: " + days;
            }
        }
        return "Assignment not found.";
    }

}
