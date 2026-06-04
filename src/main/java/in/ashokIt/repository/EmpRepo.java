package in.ashokIt.repository;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokIt.entity.EmployeeEntity;

public interface EmpRepo extends JpaRepository<EmployeeEntity, Serializable> {

}
