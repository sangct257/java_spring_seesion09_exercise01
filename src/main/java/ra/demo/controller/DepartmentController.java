package ra.demo.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.demo.dto.request.DepartmentDTO;
import ra.demo.entity.Department;
import ra.demo.service.DepartmentService;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<Department> createDepartment(
            @Valid
            @RequestBody DepartmentDTO dto){

        Department department = departmentService.createDepartment(dto);

        return new ResponseEntity<>(department, HttpStatus.CREATED);
    }
}
