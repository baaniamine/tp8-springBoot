package ma.fst.studentapi.dto;

import jakarta.validation.constraints.*;

public record StudentRequestDTO(

        // Rejects blank names before the request reaches the service layer.
        @NotBlank(message = "First name is required")
        String firstName,

        @NotBlank(message = "Last name is required")
        String lastName,

        @NotBlank(message = "Email is required")
        @Email(message = "Please provide a valid email address")
        String email,

        @NotBlank(message = "Major is required")
        String major,

        @NotNull(message = "Age is required")
        @Min(value = 18, message = "Minimum age is 18")
        @Max(value = 80, message = "Maximum age is 80")
        Integer age
) {
}
