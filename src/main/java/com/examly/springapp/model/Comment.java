package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.util.Date;

@Entity
public class Comment {
    
    @Id
    private Long commentId;


    private String content;
    private Date createdDate;

    @ManyToOne
    private Ticket ticket;

    public Comment(){
        //empty
    }

    public Long getCommentId(){
        return commentId;
    }

    public void setCommentId(Long commentId){
        this.commentId=commentId;
    }

    public String getContent(){
        return content;
    }

    public void setContent(String content){
        this.content=content;
    }

   

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }


}
