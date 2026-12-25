package com.example.demo.Model;

import jakarta.validation.constraints.*;
import jdk.jfr.BooleanFlag;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Assignment {
    @NotBlank (message = "ID cannot be empty")
    @Size(min=3 , message = "ID size must be at least 3 characters.")
    private String id;
    @NotBlank (message = "Title cannot be empty")
    @Size(min=5 , message = "Title size must be at least 5 characters.")
    private String title;
    @NotBlank (message = "Description cannot be empty")
    @Size(min=15 , message = "Description size must be at least 15 characters.")
    private String description;
    @FutureOrPresent (message = "Date should be future or present.")
    @NotNull (message = "Due date cannot be empty")
    private LocalDate dueDate;
    @Min (value = 1 ,  message = "Minimum max extension days is 1 ")
    @Max (value = 7 , message = "Maximum max extension days is 7 ")
    private int maxExtensionDays;
    private boolean extensionAllowed;
    private boolean closed;

}
