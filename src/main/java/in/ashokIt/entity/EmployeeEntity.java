package in.ashokIt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class EmployeeEntity {
	@Id
	@GeneratedValue
private Integer id;
private String name;
private String dept;
private Double salary;
private String address;
}
