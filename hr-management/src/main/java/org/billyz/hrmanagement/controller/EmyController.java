package org.billyz.hrmanagement.controller;


import jakarta.annotation.Resource;
import org.billyz.hrmanagement.entity.Employee;
import org.billyz.hrmanagement.service.EmpService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmyController {

    @Resource
    private EmpService empService;

    @GetMapping("/getEmpById/{empno}")
    public Employee getEmployee(@PathVariable Integer empno) {
        return empService.getEmpById(empno);
    }

    @PostMapping("/addEmp")
    public Employee addEmp(@RequestBody Employee employee) {
        return empService.addEmp(employee);
    }
}
