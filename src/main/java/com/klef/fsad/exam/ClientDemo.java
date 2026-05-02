package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session s = sf.openSession();

        Transaction tx = s.beginTransaction();

        Restaurent c1 = new Restaurent("Ramu", "4-6-26", "It is reserved");
        s.persist(c1);

        Restaurent c2 = new Restaurent("Somu", "14-5-26", "It is reserved");
        s.persist(c2);

        // Correct HQL update query
        String hqlUpdate = "update Restaurent set name = :name, status = :status where id = :id";

        MutationQuery q = s.createMutationQuery(hqlUpdate);
        q.setParameter("name", "Somu");
        q.setParameter("status", "The table is not reserved");
        q.setParameter("id", 1);

        int n = q.executeUpdate();

        if (n == 0) {
            System.out.println("No records are updated");
        } else {
            System.out.println("No of records changed: " + n);
        }

        tx.commit();

        s.close();
        sf.close();
    }
}

