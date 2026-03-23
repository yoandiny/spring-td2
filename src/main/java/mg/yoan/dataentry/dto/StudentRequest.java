package mg.yoan.dataentry.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class StudentRequest {
    private String Reference;
    private String FirstName;
    private String LastName;
    private Integer Age;
}
