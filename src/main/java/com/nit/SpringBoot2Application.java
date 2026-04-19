package com.nit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.nit.entity.Employee;
import com.nit.repository.EmployeessRepository;

@SpringBootApplication
public class SpringBoot2Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBoot2Application.class, args);
	}

	@Autowired
	EmployeessRepository employeessRepository;

	@Override
	public void run(String... args) throws Exception {

		Employee emp = new Employee();
		emp.setAddress("wardha");
		emp.setDep("mca");
		emp.setGender("mail");
		emp.setName("piyush");
		emp.setSalary("15000");
		emp.setId(1);

		employeessRepository.save(emp);

		System.err.println("table is creaated");
	}

}
