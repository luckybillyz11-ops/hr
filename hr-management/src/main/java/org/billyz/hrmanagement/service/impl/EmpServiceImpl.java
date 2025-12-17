package org.billyz.hrmanagement.service.impl;

import jakarta.annotation.Resource;
import org.billyz.hrmanagement.dao.EmployeeDao;
import org.billyz.hrmanagement.entity.Employee;
import org.billyz.hrmanagement.service.EmpService;
import org.springframework.stereotype.Service;

@Service
public class EmpServiceImpl implements EmpService {

    @Resource
    private EmployeeDao empDao;

    @Override
    public Employee getEmpById(Integer empno) {
        return empDao.selectById(empno);
    }

    @Override
    public Employee addEmp(Employee employee) {
        empDao.insertWithStatusCast(employee);
        return employee;
    }
}
