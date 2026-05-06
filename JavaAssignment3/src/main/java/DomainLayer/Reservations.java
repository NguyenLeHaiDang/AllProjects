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
public class Reservations {
    private int id; 
    private int bookId; 
    private int memberId; 
    private Date reservationDate; 
    private String status; 

    public Reservations() {
    }

    public Reservations(int id, int bookId, int memberId, Date reservationDate, String status) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.reservationDate = reservationDate;
        this.status = status;
    }
    
    public int getId() {
        return id; 
    }
    public void setId(int id) { 
        this.id = id; 
    }

    public int getBookId() { 
        return bookId; 
    }
    public void setBookId(int bookId) {
        this.bookId = bookId; 
    }

    public int getMemberId() { 
        return memberId; 
    }
    public void setMemberId(int memberId) { 
        this.memberId = memberId; 
    }

    public Date getReservationDate() { 
        return reservationDate; 
    }
    public void setReservationDate(Date reservationDate) { 
        this.reservationDate = reservationDate; 
    }

    public String getStatus() { 
        return status; 
    }
    public void setStatus(String status) { 
        this.status = status; 
    }

    @Override
    public String toString() {
        return "Reservations{" + "id=" + id + ", bookId=" + bookId + ", memberId=" + memberId + ", reservationDate=" + reservationDate + ", status=" + status + '}';
    }
    
}
