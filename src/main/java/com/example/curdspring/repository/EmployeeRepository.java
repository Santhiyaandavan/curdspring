package com.example.curdspring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.curdspring.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	Employee findByUsernameAndPassword(String username, String password);

	boolean existsByUsername(String username);

	boolean existsByEmail(String email);

	List<Employee> findByDepartmentIgnoreCase(String department);

	boolean existsByEmailAndIdNot(String email, Long id);

	boolean existsByMobileNumberAndIdNot(String mobileNumber, Long id);

	boolean existsByUsernameAndIdNot(String username, Long id);

	/**
	 * The keyword must already have its LIKE metacharacters escaped with a
	 * backslash; see EmployeeManagementServiceImpl#escapeLikeKeyword.
	 */
	@Query("SELECT e FROM Employee e WHERE LOWER(e.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) ESCAPE '\\' "
			+ "OR LOWER(e.email) LIKE LOWER(CONCAT('%', :keyword, '%')) ESCAPE '\\' "
			+ "OR LOWER(e.username) LIKE LOWER(CONCAT('%', :keyword, '%')) ESCAPE '\\' "
			+ "OR LOWER(e.department) LIKE LOWER(CONCAT('%', :keyword, '%')) ESCAPE '\\'")
	List<Employee> searchByKeyword(@Param("keyword") String keyword);

}
