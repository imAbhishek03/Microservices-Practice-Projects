package com.pagination.service;

import com.pagination.entity.Employee;
import com.pagination.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    public  List<Employee> findAllEmployee(int pageNo, int pageSize){

        Pageable pageable = PageRequest.of(pageNo - 1, pageSize); // subtracting -1 because index value start with 0
        List<Employee> employees = employeeRepo.findAll(pageable).getContent();
        return employees;
    }

    public  List<Employee> findAllEmployeeBySorted(int pageNo, int pageSize, String sortBy, String sortDir){

        // applying sorting technique
        Sort sort = Sort.by(sortBy);
        if(sortDir.equalsIgnoreCase("ASC"))
            sort = sort.ascending();
        else {
            sort = sort.descending();
            System.out.println("##### Descending");
        }


        Pageable pageable = PageRequest.of(pageNo - 1, pageSize, sort); // subtracting -1 because index value start with 0
        List<Employee> employees = employeeRepo.findAll(pageable).getContent();
        return employees;
    }

    public  List<Employee> findFilterredEmployees(int pageNo, int pageSize, String sortBy, String sortDir, String searchBy){

        // applying sorting technique
        Sort sort = Sort.by(sortBy);
        if(sortDir.equalsIgnoreCase("ASC"))
            sort = sort.ascending();
        else {
            sort = sort.descending();
            System.out.println("##### Descending");
        }
        List<Employee> employees = null;
        if(searchBy == null){
            Pageable pageable = PageRequest.of(pageNo - 1, pageSize, sort); // subtracting -1 because index value start with 0
            employees = employeeRepo.findAll(pageable).getContent();
        } else{
            Pageable pageable = PageRequest.of(pageNo - 1, pageSize, sort); // subtracting -1 because index value start with 0
            employees = employeeRepo.findByName(searchBy, pageable).getContent();
        }

        return employees;
    }

}
