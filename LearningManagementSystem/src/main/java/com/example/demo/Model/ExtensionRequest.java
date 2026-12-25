package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class ExtensionRequest {
    @NotBlank (message = "ID cannot be empty")
    @Size(min=3 , message = "ID size must be at least 3 characters.")
    private String id;
    @NotBlank (message = "Assignment ID cannot be empty")
    private String assignmentId;
    @NotBlank (message = "Student ID cannot be empty")
    private String studentId;
    @NotBlank (message = "Reason cannot be empty")
    @Size(min=20 , message = "Reason size must be at least 20 characters.")
    private String reason;
    @Min(value = 1 ,  message = "Minimum requested days is 1 ")
    @Max(value = 7 , message = "Maximum requested days is 7 ")
    private int requestedDays;
    private LocalDate requestDate;
    @Pattern(regexp ="^(Pending|Approved|Rejected)$")
    private String status;
    private LocalDate extendedDueDate;

}
