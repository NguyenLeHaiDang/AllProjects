/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DomainLayer;

import java.sql.Date;

/**
 *
 * @author ADMIN
 */
public class Members {
    private int id;
    private String name; 
    private String email; 
    private String phone; 
    private Date membershipDate; 

    public Members() {
    }

    public Members(int id, String name, String email, String phone, Date membershipDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.membershipDate = membershipDate;
    }
    
    public int getId() { 
        return id;
    }
    public void setId(int id) { 
        this.id = id;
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

    public String getPhone() { 
        return phone; 
    }
    public void setPhone(String phone) { 
        this.phone = phone; 
    }

    public Date getMembershipDate() { 
        return membershipDate; 
    }
    public void setMembershipDate(Date membershipDate) { 
        this.membershipDate = membershipDate; 
    }

    @Override
    public String toString() {
        return "Members{" + "id=" + id + ", name=" + name + ", email=" + email + ", phone=" + phone + ", membershipDate=" + membershipDate + '}';
    }
    
}
