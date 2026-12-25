package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.ExtensionRequest;
import com.example.demo.Service.ExtensionRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/extention-request")
@RequiredArgsConstructor
public class ExtensionRequestController {

    private final ExtensionRequestService extensionRequestService;

    // 1. Get
    @GetMapping("/get")
    public ResponseEntity<?> getRequests() {

        return ResponseEntity.status(200)
                .body(extensionRequestService.getRequests());
    }

    // 2. Add
    @PostMapping("/add")
    public ResponseEntity<?> addRequest(
            @RequestBody @Valid ExtensionRequest request,
            Errors errors) {

        if (errors.hasErrors())
            return ResponseEntity.status(400).body(
                    new ApiResponse(errors.getFieldError()
                            .getDefaultMessage()));

        String result = extensionRequestService.addRequest(request);

        if (!result.equals("Success"))
            return ResponseEntity.status(400)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(201)
                .body(new ApiResponse("Request added successfully."));
    }

    // 3. Update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateRequest(
            @PathVariable String id,
            @RequestBody @Valid ExtensionRequest request,
            Errors errors) {

        if (errors.hasErrors())
            return ResponseEntity.status(400).body(
                    new ApiResponse(errors.getFieldError()
                            .getDefaultMessage()));

        String result = extensionRequestService
                .updateRequest(id, request);

        if (!result.equals("Success"))
            return ResponseEntity.status(400)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(200)
                .body(new ApiResponse("Request updated successfully."));
    }

    // 4. Delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteRequest(
            @PathVariable String id) {

        String result = extensionRequestService.deleteRequest(id);

        if (!result.equals("Success"))
            return ResponseEntity.status(400)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(200)
                .body(new ApiResponse("Request deleted successfully."));
    }

    // 5. Approve request
    @PutMapping("/approve/{id}")
    public ResponseEntity<?> approveRequest(
            @PathVariable String id) {

        String result = extensionRequestService.approveRequest(id);

        if (!result.equals("Request approved successfully."))
            return ResponseEntity.status(400)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(200)
                .body(new ApiResponse(result));
    }

    // 6. Reject request
    @PutMapping("/reject/{id}")
    public ResponseEntity<?> rejectRequest(
            @PathVariable String id) {

        String result = extensionRequestService.rejectRequest(id);

        if (!result.equals("Request rejected successfully."))
            return ResponseEntity.status(400)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(200)
                .body(new ApiResponse(result));
    }

    // 7. Check submission eligibility
    @GetMapping("/can-submit/{studentId}/{assignmentId}")
    public ResponseEntity<?> canSubmit(
            @PathVariable String studentId,
            @PathVariable String assignmentId) {

        String result = extensionRequestService
                .canSubmit(studentId, assignmentId);

        if (result.equals("Assignment not found."))
            return ResponseEntity.status(404)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(200)
                .body(new ApiResponse(result));
    }

    // 8. Close expired assignments
    @PutMapping("/close-expired")
    public ResponseEntity<?> closeExpiredAssignments() {

        String result = extensionRequestService
                .closeExpiredAssignments();

        return ResponseEntity.status(200)
                .body(new ApiResponse(result));
    }
}
