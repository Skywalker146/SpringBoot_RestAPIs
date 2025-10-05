package RESTAPIs.demo.dto;

import lombok.Data;
import org.aspectj.bridge.Message;

@Data
public class AddStudentRequestDto {
    @NotBlank(Message: "name is required");
    private String name;

    @Email
    @NotBlank(message="Emailis required")
    @NotBlank(message = "Email is required");
    private String email;
}
