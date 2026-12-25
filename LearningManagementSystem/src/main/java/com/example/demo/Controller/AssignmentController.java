package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Assignment;
import com.example.demo.Service.AssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/assignment")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    // 1. Get
    @GetMapping("/get")
    public ResponseEntity<?> getAssignments() {

        return ResponseEntity.status(200)
                .body(assignmentService.getAssignments());
    }

    // 2. Add
    @PostMapping("/add")
    public ResponseEntity<?> addAssignment(
            @RequestBody @Valid Assignment assignment,
            Errors errors) {

        if (errors.hasErrors())
            return ResponseEntity.status(400).body(
                    new ApiResponse(errors.getFieldError()
                            .getDefaultMessage()));

        String result = assignmentService.addAssignment(assignment);

        if (!result.equals("Assignment added successfully."))
            return ResponseEntity.status(400)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(201)
                .body(new ApiResponse(result));
    }

    // 3. Update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAssignment(
            @PathVariable String id,
            @RequestBody @Valid Assignment assignment,
            Errors errors) {

        if (errors.hasErrors())
            return ResponseEntity.status(400).body(
                    new ApiResponse(errors.getFieldError()
                            .getDefaultMessage()));

        String result = assignmentService
                .updateAssignment(id, assignment);

        if (!result.equals("Assignment updated successfully."))
            return ResponseEntity.status(400)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(200)
                .body(new ApiResponse(result));
    }

    // 4. Delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAssignment(
            @PathVariable String id) {

        String result = assignmentService.deleteAssignment(id);

        if (!result.equals("Assignment deleted successfully."))
            return ResponseEntity.status(400)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(200)
                .body(new ApiResponse(result));
    }

    // 5. Enable extension
    @PutMapping("/enable-extension/{id}")
    public ResponseEntity<?> enableExtension(
            @PathVariable String id) {

        String result = assignmentService.enableExtension(id);

        if (!result.equals("Extension enabled successfully."))
            return ResponseEntity.status(400)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(200)
                .body(new ApiResponse(result));
    }

    // 6. Disable extension
    @PutMapping("/disable-extension/{id}")
    public ResponseEntity<?> disableExtension(
            @PathVariable String id) {

        String result = assignmentService.disableExtension(id);

        if (!result.equals("Extension disabled successfully."))
            return ResponseEntity.status(400)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(200)
                .body(new ApiResponse(result));
    }

    // 7. Increase extension days
    @PutMapping("/increase-extension/{id}/{days}")
    public ResponseEntity<?> increaseExtensionDays(
            @PathVariable String id,
            @PathVariable int days) {

        String result = assignmentService
                .increaseExtensionDays(id, days);

        if (!result.equals("Extension days increased successfully."))
            return ResponseEntity.status(400)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(200)
                .body(new ApiResponse(result));
    }

    // 8. Calculate remaining days
    @GetMapping("/remaining-days/{id}")
    public ResponseEntity<?> calculateRemainingDays(
            @PathVariable String id) {

        String result = assignmentService
                .calculateRemainingDays(id);

        if (result.equals("Assignment not found."))
            return ResponseEntity.status(404)
                    .body(new ApiResponse(result));

        return ResponseEntity.status(200)
                .body(new ApiResponse(result));
    }

}
