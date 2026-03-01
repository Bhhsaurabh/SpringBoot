package com.exampledemo.demo;

import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController // instead of @Controller and @ResponseBody
public class DemoController {
    @Autowired
    private EmployeeJpaRepository jpa;
    @GetMapping("/demo")
    public String demo(){
        return "Hello World";
    }
    // lets do for request param

    @GetMapping("/demo2")
    public String demo2(@RequestParam  String name){
        System.out.println("name is "+name);
        return "Hello "+name;
    }
    @PostMapping("/emp")
    //let use request body to create employee
    public String createEmp(@RequestBody Employee e){
        jpa.save(e);
        return "Employee created successfully";
    }
    //get id
    @GetMapping("get-id/{id}")
    public Employee getId(@PathVariable  int id){
        Optional<Employee> emp = jpa.findById(id);
       if(emp.isPresent()){
           return emp.get();
       }else{
           return null;
       }
    }
    //get all details
    @GetMapping("/get-all")
    public List<Employee> getAllEmp(){
        List<Employee> res = jpa.findAll();
        return res;
    }

    //update employee
    @PutMapping("/update-emp/{id}")
    public String updateEmp(@PathVariable int id , @RequestBody Employee e){
        Employee emp = getId(id);
        //emp.setId(e.getId());
        emp.setName(e.getName());
        emp.setDepartment(e.getDepartment());
        jpa.save(emp);
        return "Employee updated successfully";

    }

    @PatchMapping("update-field/{id}")
    public String updateEmpField(@PathVariable int id , @RequestBody Employee e){
        Employee emp = getId(id);
        if(emp != null){
            if(e.getName() != null){
                emp.setName(e.getName());
            }if(e.getDepartment() != null){
                emp.setDepartment(e.getDepartment());
            }
            jpa.save(emp);
            return "Employee updated successfully";
        }else{
            return "Employee not found";
        }
    }
    // delete employee
    @DeleteMapping("/delete-emp/{id}")
    public String deleteEmp(@PathVariable int id){
        Employee emp = getId(id);
        if(emp != null){
            jpa.delete(emp);
            return "Employee deleted successfully";
        }else{
            return "Employee not found";
        }
    }
    // find by name
    @GetMapping("/find-name/{name}")
    public Employee getByName(@PathVariable String name) {
        return jpa.getByName(name);
    }
    // find by name and email
    @GetMapping("/find-name-email/{name}/{email}")
    public Employee getByNameAndEmail(@PathVariable String name , @PathVariable String email){
        return jpa.getByNameAndEmail(name,email);
    }
    @PutMapping("/update-name/{oldName}/{newName}")
    public String updateByName(@PathVariable String oldName , @PathVariable String newName) {
        int res = jpa.updateByName(oldName, newName);
        if (res > 0) {
            return "Employee name updated successfully";
        } else {
            throw new EmployeeNotFound("Employee name not found");
        }
    }

    @GetMapping("get-page/{pageno}/{size}")
    public List<Employee>getPage(@PathVariable  int pageno , @PathVariable  int size){
        Page<Employee>pageable = jpa.findAll(PageRequest.of(pageno , size));
        return pageable.getContent();
    }

}
