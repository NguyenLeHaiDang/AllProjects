/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DomainLayer;

import java.util.Date;

/**
 *
 * @author ADMIN
 */
public class Student {
    private int studentId;       
    private String firstName;    
    private String lastName;     
    private Date dateOfBirth;    
    private String gender;      
    private String email;      
    private String phoneNumber;  
    private String course;       
    private int yearOfStudy;  
    private float gpa;          

    public Student() {
    }
    
    public Student(int studentId, String firstName, String lastName, Date dateOfBirth, 
                   String gender, String email, String phoneNumber, String course, 
                   int yearOfStudy, float gpa) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.course = course;
        this.yearOfStudy = yearOfStudy;
        this.gpa = gpa;
    }

    public int getStudentId() { 
        return studentId; 
    }
    
    public void setStudentId(int studentId) { 
        this.studentId = studentId; 
    }

    public String getFirstName() { 
        return firstName; 
    }
    
    public void setFirstName(String firstName) { 
        this.firstName = firstName; 
    }

    public String getLastName() { 
        return lastName; 
    }
    
    public void setLastName(String lastName) { 
        this.lastName = lastName; 
    }

    public Date getDateOfBirth() { 
        return dateOfBirth; 
    }
    
    public void setDateOfBirth(Date dateOfBirth) { 
        this.dateOfBirth = dateOfBirth; 
    }

    public String getGender() { 
        return gender; 
    }
    
    public void setGender(String gender) { 
        this.gender = gender; 
    }

    public String getEmail() { 
        return email; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }

    public String getPhone() { 
        return phoneNumber; 
    }
    
    public void setPhone(String phoneNumber) { 
        this.phoneNumber = phoneNumber; 
    }

    public String getCourse() { 
        return course; 
    }
    
    public void setCourse(String course) { 
        this.course = course; 
    }

    public int getYearOfStudy() { 
        return yearOfStudy; 
    }
    public void setYearOfStudy(int yearOfStudy) { 
        this.yearOfStudy = yearOfStudy; 
    }

    public float getGpa() { 
        return gpa; 
    }
    
    public void setGpa(float gpa) { 
        this.gpa = gpa; 
    }

    @Override
    public String toString() {
        return "Student{" + "studentId=" + studentId + ", firstName=" + firstName + ", lastName=" + lastName + ", dateOfBirth=" + dateOfBirth + ", gender=" + gender + ", email=" + email + ", phoneNumber=" + phoneNumber + ", course=" + course + ", yearOfStudy=" + yearOfStudy + ", gpa=" + gpa + '}';
    }
    
}
