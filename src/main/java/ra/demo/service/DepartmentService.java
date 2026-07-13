package ra.demo.service;

import ra.demo.dto.request.DepartmentDTO;
import ra.demo.entity.Department;

public interface DepartmentService {
    Department createDepartment(DepartmentDTO dto);
}
