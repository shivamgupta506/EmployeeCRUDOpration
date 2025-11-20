package com.tasktest;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	@Query("SELECT CASE WHEN COUNT (e)>0 THEN TRUE ELSE FALSE END FROM Employee e WHERE e.name = :name")
	boolean isExists(@Param("name")String name);

}
