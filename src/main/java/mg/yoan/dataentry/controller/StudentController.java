package mg.yoan.dataentry.controller;

import mg.yoan.dataentry.dto.StudentRequest;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private List<StudentRequest> StudentList = new ArrayList<>();

    @PostMapping
    public String students(@RequestBody StudentRequest studentRequest) {
        StudentList.add(studentRequest);
        return "First name :" + studentRequest.getFirstName() + " Last name :" + studentRequest.getLastName();

    }
}
