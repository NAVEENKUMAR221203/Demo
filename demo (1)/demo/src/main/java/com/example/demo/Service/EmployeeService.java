package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Employee;
import com.example.demo.Repository.EmployeeRepo;

@Service
public class EmployeeService {
     @Autowired
     private  EmployeeRepo employeeRepo;

     public void createEmployee(Employee employee)
     {
         employeeRepo.save(employee);
        
     }
     public List<Employee> listEmployee()
     {
        return employeeRepo.findAll();
     }
     public Employee findidEmployee(int id)
     {
         return employeeRepo.findById(id).orElse(null);
     }
     public boolean update(int id,Employee employee)
     {
        if(this.findidEmployee(id)==null)
        {
            return false;
        }
        try{
            employeeRepo.save(employee);
        }
        catch(Exception e)
        {
            return false;
        }
        return true;
     }
     
     public boolean delete(int id,Employee employee)
     {
        if(this.findidEmployee(id)==null)
        {
            return false;
        }
        try{
            employeeRepo.deleteById(id);
        }
        catch(Exception e)
        {
            return false;
        }
        return true;
     }
     


    
}
