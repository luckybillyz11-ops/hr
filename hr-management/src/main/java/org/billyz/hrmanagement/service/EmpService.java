package org.billyz.hrmanagement.service;

import org.billyz.hrmanagement.entity.Employee;

public interface EmpService {

    Employee getEmpById(Integer empno);

    Employee addEmp(Employee employee);

}
