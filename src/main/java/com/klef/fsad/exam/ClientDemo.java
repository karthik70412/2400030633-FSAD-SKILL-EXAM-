package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo
{
public static void main(String[] args)
{
Configuration c = new Configuration();
c.configure();

SessionFactory sf = c.buildSessionFactory();

Session s = sf.openSession();

Transaction t = s.beginTransaction();

Vehicle v = new Vehicle();
v.setName("Car");
v.setDescription("Red Car");
v.setDate(new Date());
v.setStatus("Available");

s.save(v);

t.commit();

System.out.println("Vehicle Inserted");

Transaction t2 = s.beginTransaction();

Vehicle v2 = s.get(Vehicle.class,1);

if(v2!=null)
{
v2.setName("Updated Car");
v2.setStatus("Sold");

s.update(v2);
System.out.println("Vehicle Updated");
}

t2.commit();

s.close();
sf.close();
}
}