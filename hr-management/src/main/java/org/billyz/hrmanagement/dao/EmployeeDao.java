package org.billyz.hrmanagement.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.billyz.hrmanagement.entity.Employee;

@Mapper
public interface EmployeeDao extends BaseMapper<Employee> {
    @Insert("""
            INSERT INTO emp (ename, status, job, mgr, hiredate, sal, comm, deptno)
            VALUES (#{ename}, CAST(#{status} AS emp_status), #{job}, #{mgr}, #{hiredate}, #{sal}, #{comm}, #{deptno})
            """)
    int insertWithStatusCast(Employee employee);
}
