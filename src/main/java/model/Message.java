package model;

import java.util.Date;

public class Message {
    private Date date;
    private String message;

    public Message() {}

    public Message(Date date, String message) {
        this.date = date;
        this.message = message;
    }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String toString() {
        return date + " : " + message;
    }
}