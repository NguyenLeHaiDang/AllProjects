/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DomainLayer;

/**
 *
 * @author ADMIN
 */
public class Book {
    private int id; 
    private String title; 
    private String author; 
    private int publishedYear; 
    private boolean available; 

    public Book() {
    }

    public Book(int id, String title, String author, int publishedYear, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.available = available;
    }
    
    public int getId() { 
        return id; 
    }
    public void setId(int id) { 
        this.id = id; 
    }

    public String getTitle() { 
        return title; 
    }
    public void setTitle(String title) { 
        this.title = title; 
    }

    public String getAuthor() { 
        return author; 
    }
    public void setAuthor(String author) { 
        this.author = author; 
    }

    public int getPublishedYear() { 
        return publishedYear; 
    }
    public void setPublishedYear(int publishedYear) { 
        this.publishedYear = publishedYear; 
    }

    public boolean isAvailable() { 
        return available; 
    }
    public void setAvailable(boolean available) { 
        this.available = available; 
    }

    @Override
    public String toString() {
        return "Book{" + "id=" + id + ", title=" + title + ", author=" + author + ", publishedYear=" + publishedYear + ", available=" + available + '}';
    }
    
}
