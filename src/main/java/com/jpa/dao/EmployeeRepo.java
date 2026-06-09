package com.jpa.dao;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import java.util.List;


public interface EmployeeRepo extends CrudRepository<Employee, Integer> {
//List<Employee> findByEmployeeName(String employeeName);

//List<Employee> findByEmployeeAddressIn(List<String> locations);
@Query(value="From Employee")
List<Employee> getAllDataFromEmployeeTable();

@Query(value="select * from employee_data" ,nativeQuery=true)
List<Employee> getAllDataFromEmployeeTableNativeSQL();
}
