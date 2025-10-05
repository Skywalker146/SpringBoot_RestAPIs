package RESTAPIs.demo.controller;

import RESTAPIs.demo.dto.StudentDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    @GetMapping("/student")
    public StudentDto getStudent(){

        return new StudentDto(4L, "lakshay", "lakshay@gmail.com");

    }
    @GetMapping("/student/{id}")
    public StudentDto getStudentById(){

        return new StudentDto(4L, "lakshay", "lakshay@gmail.com");

    }
    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody){
        return ResponseEntity.status(HttpStatus.CREATED).body(getStudent())
    }
}
