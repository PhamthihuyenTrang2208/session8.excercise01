package com.example.session8.Controller;

import com.example.session8.exception.StudentNotFoundException;
import com.example.session8.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private final List<StudentModel>students =List.of(
            new StudentModel("SV001","NGUYỄN VĂN A","CNTT"),
            new StudentModel("SV002","Trấn Thị B","kế toán"),
            new StudentModel("SV003","Lê Văn C","Marketing")
    );
    @GetMapping("/{id}")
    public StudentModel getById(@PathVariable String id){
        return students.stream()
                .filter(s->s.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElseThrow(()-> new StudentNotFoundException("Sinh viên không tồn tại"));
    }

}
