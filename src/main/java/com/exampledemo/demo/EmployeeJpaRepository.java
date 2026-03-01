package com.exampledemo.demo;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EmployeeJpaRepository extends JpaRepository<Employee,Integer> {
    public Employee getByName(String name);
    public Employee getByDepartment(String department);
    public Employee getByNameAndEmail(String name , String email);
    @Modifying
    @Transactional // for dml operations
    @Query(value = "update employee set name =:newName where name =:oldName" , nativeQuery = true)
    public int updateByName(@Param("oldName") String oldName , @Param("newName") String newName);
}
