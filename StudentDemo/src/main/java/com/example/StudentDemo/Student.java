package com.example.StudentDemo;


import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    private int id;

    private String name;
    private String email;
    private String course;
    private int age;

    public Student() {}

    public Student(String name, String email, String course,int age) {
    
        this.name = name;
        this.email = email;
        this.course = course;
        this.age = age;
       
        
    }
   public String toString() {
	   return "Id: "+id+" Name: "+name+" Email: "+email+" Course: "+course+" Age: "+age;
   }

    public int getId() { 
    	return id;
    	}
    public void setId(int id) {
    	this.id = id;
    }
    public int getAge() { 
    	return age;
    	}
    public void setAge(int age) {
    	this.age = age;
    }

    public String getName() { 
    	return name; 
    	}

    public void setName(String name) { 
    	this.name = name;
    	}

    public String getEmail() { 
    	return email;
    	}

    public void setEmail(String email) { 
    	this.email = email;
    	}
    
    public void setCourse(String course) {
    	this.course=course;
    }
    
    public String getCourse() {
    	return course;
    }
    
    
}
    
