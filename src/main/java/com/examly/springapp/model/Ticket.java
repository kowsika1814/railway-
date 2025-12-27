package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Ticket {
    
    @Id
    private Long ticketId;
    private String subject;
    private String description;
    private String status;
    private String assignedTo;

    @ManyToOne
    private Project project;

    @ManyToOne
    private Category category;

    public Ticket(){
        //empty
    }

    public Long getTicketId(){
        return ticketId;
    }

    public void setTicketId(Long ticketId){
        this.ticketId=ticketId;
    }

    public String getSubject(){
        return subject;
    }

    public void setSubject(String subject){
        this.subject=subject;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description=description;
    }

    public String getStatus(){
        return status;
    }

    public void setStatus(String status){
        this.status=status;
    }

    public String getAssignedTo(){
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo){
        this.assignedTo=assignedTo;
    }

    public Project getProject(){
        return project;
    }

    public void setProject(Project project){
        this.project=project;
    }

    public Category getCategory(){
        return category;
    }

    public void setCategory(Category category){
        this.category=category;
    }
}

