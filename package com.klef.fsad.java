package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "supplier")
class Supplier 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;

    public Supplier() {}

    public Supplier(String name, String description, Date date, String status) 
    {
        this.name = name;
        this.description = description;
        this.date = date;
        this.status = status;
    }

    public int getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // Hibernate Configuration
        SessionFactory factory = new Configuration()
                .configure() // reads hibernate.cfg.xml
                .addAnnotatedClass(Supplier.class)
                .buildSessionFactory();

        // ---------- INSERT ----------
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Supplier s = new Supplier(
                "ABC Suppliers",
                "Electronics",
                new Date(),
                "ACTIVE"
        );

        session.save(s);
        tx.commit();
        session.close();

        System.out.println("Inserted ID: " + s.getId());

        // ---------- UPDATE ----------
        Session session2 = factory.openSession();
        Transaction tx2 = session2.beginTransaction();

        Supplier sup = session2.get(Supplier.class, s.getId());

        if (sup != null) 
        {
            sup.setName("Updated Name");
            sup.setStatus("INACTIVE");

            session2.update(sup);
            tx2.commit();
            System.out.println("Updated Successfully");
        } 
        else 
        {
            System.out.println("Record not found");
        }

        session2.close();
        factory.close();
    }
}