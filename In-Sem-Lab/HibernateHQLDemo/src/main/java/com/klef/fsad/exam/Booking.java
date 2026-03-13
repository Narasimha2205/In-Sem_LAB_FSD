package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="booking")

public class Booking {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

private String name;

@Temporal(TemporalType.DATE)
private Date date;

private String status;

private String location;

public Booking(){}

public Booking(String name, Date date, String status, String location)
{
this.name=name;
this.date=date;
this.status=status;
this.location=location;
}

public int getId(){ return id; }

public String getName(){ return name; }

public Date getDate(){ return date; }

public String getStatus(){ return status; }

public String getLocation(){ return location; }

}