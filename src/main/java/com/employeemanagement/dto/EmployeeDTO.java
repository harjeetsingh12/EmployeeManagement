package com.employeemanagement.dto;
import com.employeemanagement.annotations.EmployeeRoleValidation;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
    private Long id;

    @NotBlank(message = "Required field in employee management: name")
    @Size(min = 3, max = 10, message = "Name should be in between 3 to 10m character")
    private String name;

    @NotBlank(message = "Email of employee can not be null")
    @Email(message = "Email should be valid including @")
    private String email;

    @NotNull(message = "Age should not be null")
    @Min(value = 18, message = "Employee age must be at least 18")
    @Max(value = 60, message = "Employee age cannot exceed 60")
    private int age;

    @NotBlank(message = "Role of employee should be USER or ADMIN")
    @EmployeeRoleValidation
    private String role;

    @NotNull(message = "Salary of employee should not be null")
    @Positive(message = "Salary of employee must be positive")
    @Digits(
            integer = 12,
            fraction = 2,
            message = "Salary must have maximum 12 integer digits and 2 decimal places"
    )
    @DecimalMax(value = "100000.99", message = "Salary must not exceed 100000.99")
    @DecimalMin(value = "100.50", message = "Salary must be at least 100.50")
    private Double salary;

    @NotNull(message = "Date of joining is required")
    @PastOrPresent(message = "Date of joining of employee must be present or past date")
    private LocalDate dateOfJoining;

    @AssertTrue(message = "Employee should be active")
    private Boolean isActive;

    @Override
    public String toString() {
        return "EmployeeDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", dateOfJoining=" + dateOfJoining +
                ", isActive=" + isActive +
                '}';
    }
}

