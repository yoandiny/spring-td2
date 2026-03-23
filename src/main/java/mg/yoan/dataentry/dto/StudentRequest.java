package mg.yoan.dataentry.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentRequest {
    private String Reference;
    private String FirstName;
    private String LastName;
    private Integer Age;
}
