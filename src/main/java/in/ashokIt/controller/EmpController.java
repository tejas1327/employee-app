package in.ashokIt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.ashokIt.entity.EmployeeEntity;
import in.ashokIt.repository.EmpRepo;

@Controller
public class EmpController {

	@Autowired
	public EmpRepo repo;
	
	@GetMapping("/")
	public String loadForm(Model model, EmployeeEntity entity) {
		model.addAttribute("employee", new EmployeeEntity());
		return "index";
	}

	@GetMapping("/employee")
	public String getEmpData(Model model) {
		List<EmployeeEntity> list = repo.findAll();
		model.addAttribute("employees", list);
		return "employee";
	}

	
	@PostMapping("/save")
	public String saveData(Model model,EmployeeEntity emp) {
		repo.save(emp);
	    if(emp.getId() !=null) {
	    	model.addAttribute("employee",emp);
	    	model.addAttribute("msg","Data saved...");
	    }
		return "index";
	}
	
	@GetMapping("/delete")
	public String deleteEmp (@RequestParam ("id") Integer id,Model model  ) {
		repo.deleteById(id);
		System.out.println(id);
		model.addAttribute("msg","Employee Deleted");
	    return "redirect:/employee";
	}

}
