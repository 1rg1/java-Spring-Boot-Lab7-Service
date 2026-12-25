package com.example.demo.Service;

import com.example.demo.Model.Assignment;
import com.example.demo.Model.ExtensionRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ExtensionRequestService {

    private final AssignmentService assignmentService;
    ArrayList<ExtensionRequest> requests = new ArrayList<>();

    public ArrayList<ExtensionRequest> getRequests() {
        return requests;
    }

    public String addRequest(ExtensionRequest request) {

        for (ExtensionRequest e : requests) {
            if (e.getId().equals(request.getId()))
                return "Request ID already exists.";
        }

        for (Assignment a : assignmentService.getAssignments()) {
            if (a.getId().equals(request.getAssignmentId())) {

                if (a.isClosed())
                    return "Assignment is closed.";

                if (!a.isExtensionAllowed())
                    return "Extension is not allowed.";

                if (a.getDueDate().isBefore(LocalDate.now()))
                    return "Assignment deadline has passed.";

                if (request.getRequestedDays() > a.getMaxExtensionDays())
                    return "Requested days exceed the allowed limit.";

                for (ExtensionRequest e : requests) {
                    if (e.getStudentId().equals(request.getStudentId())
                            && e.getAssignmentId().equals(request.getAssignmentId())
                            && !e.getStatus().equals("Rejected"))
                        return "Student already has an active request.";
                }

                request.setStatus("Pending");
                request.setRequestDate(LocalDate.now());
                request.setExtendedDueDate(null);

                requests.add(request);
                return "Success";
            }
        }
        return "Assignment not found.";
    }

    public String updateRequest(String id,ExtensionRequest request) {
        for (ExtensionRequest e : requests) {
            if (e.getId().equals(id)) {

                if (!e.getStatus().equals("Pending"))
                    return "Only pending requests can be updated.";

                for (Assignment a : assignmentService.getAssignments()) {
                    if (a.getId().equals(e.getAssignmentId())) {

                        if (a.isClosed() || !a.isExtensionAllowed())
                            return "Extension is not available.";

                        if (a.getDueDate().isBefore(LocalDate.now()))
                            return "Assignment deadline has passed.";

                        if (request.getRequestedDays() > a.getMaxExtensionDays())
                            return "Requested days exceed the allowed limit.";

                        e.setReason(request.getReason());
                        e.setRequestedDays(request.getRequestedDays());

                        return "Success";
                    }
                }
                return "Assignment not found.";
            }
        }
        return "Request not found.";
    }

    public String deleteRequest(String id) {
        for (ExtensionRequest e : requests) {
            if (e.getId().equals(id)) {

                if (!e.getStatus().equals("Pending"))
                    return "Only pending requests can be deleted.";

                requests.remove(e);
                return "Success";
            }
        }
        return "Request not found.";
    }

    public String approveRequest(String id) {
        for (ExtensionRequest e : requests) {
            if (e.getId().equals(id)) {

                if (!e.getStatus().equals("Pending"))
                    return "Request is not pending.";

                for (Assignment a : assignmentService.getAssignments()) {
                    if (a.getId().equals(e.getAssignmentId())) {

                        if (a.isClosed())
                            return "Assignment is closed.";

                        LocalDate newDate = a.getDueDate()
                                .plusDays(e.getRequestedDays());

                        if (newDate.isBefore(LocalDate.now()))
                            return "Extension deadline has passed.";

                        e.setExtendedDueDate(newDate);
                        e.setStatus("Approved");

                        return "Request approved successfully.";
                    }
                }
                return "Assignment not found.";
            }
        }
        return "Request not found.";
    }
    public String rejectRequest(String id) {

        for (ExtensionRequest e : requests) {
            if (e.getId().equals(id)) {

                if (!e.getStatus().equals("Pending"))
                    return "Request is not pending.";

                e.setStatus("Rejected");

                return "Request rejected successfully.";
            }
        }
        return "Request not found.";
    }

    public String canSubmit(String studentId, String assignmentId) {

        for (Assignment a : assignmentService.getAssignments()) {
            if (a.getId().equals(assignmentId)) {

                if (a.isClosed())
                    return "Assignment is closed.";

                LocalDate deadline = a.getDueDate();

                for (ExtensionRequest e : requests) {
                    if (e.getStudentId().equals(studentId)
                            && e.getAssignmentId().equals(assignmentId)
                            && e.getStatus().equals("Approved")) {

                        deadline = e.getExtendedDueDate();
                        break;
                    }
                }
                if (deadline.isBefore(LocalDate.now()))
                    return "Submission deadline has passed.";

                return "Student can submit the assignment.";
            }
        }
        return "Assignment not found.";
    }

    public String closeExpiredAssignments() {

        int count = 0;

        for (Assignment a : assignmentService.getAssignments()) {

            if (!a.isClosed()
                    && a.getDueDate().isBefore(LocalDate.now())) {

                boolean canClose = true;

                for (ExtensionRequest e : requests) {

                    if (e.getAssignmentId().equals(a.getId())) {

                        if (e.getStatus().equals("Pending")) {
                            canClose = false;
                            break;
                        }

                        if (e.getStatus().equals("Approved")
                                && !e.getExtendedDueDate()
                                .isBefore(LocalDate.now())) {

                            canClose = false;
                            break;
                        }
                    }
                }

                if (canClose) {
                    a.setClosed(true);
                    count++;
                }
            }
        }
        return count + " assignments closed successfully.";
    }

}
