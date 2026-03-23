package ma.fst.studentapi.dto;

// Represents the student data returned to API consumers.
public record StudentResponseDTO(
        Long id,
        String firstName,
        String lastName,
        String email,
        String major,
        Integer age
) {
}
