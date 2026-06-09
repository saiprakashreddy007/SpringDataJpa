package com.jpa;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jpa.dao.Employee;
import com.jpa.dao.EmployeeRepo;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(SpringDataJpaApplication.class, args);
		EmployeeRepo er = ctx.getBean(EmployeeRepo.class);
		

//		
//		Employee e1 = new Employee();
//		e1.setEmployeeId(102);
//		e1.setEmployeeName("arun");
//		e1.setEmployeeAddress("mpa");
//		e1.setEmployeeMobileNumber(987456123l);
//		e1.setEmployeeSalary(178000.0);
//		
//		Employee e2 = new Employee();
//		e2.setEmployeeId(103);
//		e2.setEmployeeName("junn");
//		e2.setEmployeeAddress("hyd");
//		e2.setEmployeeMobileNumber(8855358l);
//		e2.setEmployeeSalary(25325.0);
//		
//		List<Employee> l=Arrays.asList(e1,e2);
//		er.saveAll(l);
		
//		Optional<Employee> byId = er.findById(101);
//		if(byId.isPresent()) {
//			Employee employee = byId.get();
//			System.out.println(employee);
//		}
//		System.out.println("Data inserted succedfully");
		
//		List<Integer> list=Arrays.asList(101,102,103);
//		Iterable<Employee> allById = er.findAllById(list);
//		for(Employee e:allById) {
//			System.out.println(e);
//		}
		
//		Iterable<Employee> l=er.findAll();
//		for(Employee e:l) {
//			System.out.println(e);
//		}
//		long c = er.count();
//		System.out.println(c);
//boolean existsById = er.existsById(1012);
//	System.out.println(existsById);
	
//	er.deleteById(101);
//		er.deleteAllById(Arrays.asList(101,102,103));
	
//	List<Employee> byEmployeeName = er.findByEmployeeName("arjun");
//	System.out.println(byEmployeeName);
	List<String> locations=Arrays.asList("Hyderabad","Chennai");
	List<Employee> employeesData=er.findByEmployeeAddressIn(locations);
	for(Employee e:employeesData) {
		System.out.println(e);
	}
	}

}
