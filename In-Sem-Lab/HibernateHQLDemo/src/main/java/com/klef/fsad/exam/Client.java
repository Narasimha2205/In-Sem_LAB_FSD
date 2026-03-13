package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.*;

public class Client {

public static void main(String[] args)
{

Configuration cfg = new Configuration().configure();
SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Transaction tx = session.beginTransaction();

Booking b1 = new Booking("Ravi",new Date(),"Confirmed","Hyderabad");
Booking b2 = new Booking("Sita",new Date(),"Pending","Vijayawada");

session.save(b1);
session.save(b2);

tx.commit();

System.out.println("Inserted Successfully");

Query q = session.createQuery("from Booking");
List<Booking> list = q.list();

for(Booking b:list)
{
System.out.println(b.getId()+" "+b.getName()+" "+b.getStatus()+" "+b.getLocation());
}

session.close();
sf.close();

}
}