package com.example.EmployeeDemo;

import jakarta.persistence.*;

@Entity
public class Employee {

    @Id
    private int id;

    private String name;
    private String dept;
    private int sal;
    private String joiningdate;

    public Employee() {}

    public Employee(String name, String dept, int sal,String joiningdate) {
    
        this.name = name;
        this.dept = dept;
        this.sal = sal;
        this.joiningdate = joiningdate;
       
        
    }
   public String toString() {
	   return "Id: "+id+" Name: "+name+" Dept: "+dept+" Salary: "+sal+" Joining Date: "+joiningdate;
   }

    public int getId() { 
    	return id;
    	}
    
    public void setId(int id) {
    	this.id = id;
    }
    
    public int getsalary() { 
    	return sal;
    	}
    public void setSalary(int sal) {
    	this.sal = sal;
    }

    public String getName() { 
    	return name; 
    	}

    public void setName(String name) { 
    	this.name = name;
    	}

    public String getDept() { 
    	return dept;
    	}

    public void setDept(String dept) { 
    	this.dept = dept;
    	}
    
    public void setDate(String joiningdate) {
    	this.joiningdate=joiningdate;
    }
    
    public String getDate() {
    	return joiningdate;
    }
    
    
}
    
