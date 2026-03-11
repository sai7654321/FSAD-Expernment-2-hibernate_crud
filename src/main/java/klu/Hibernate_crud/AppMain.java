package klu.Hibernate_crud;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class AppMain {

    public static void main(String[] args) {

        // Create SessionFactory
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();

        // ================= INSERT =================
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        App e1 = new App();
        e1.setName("Rahul");
        e1.setGender("Male");
        e1.setSalary(45000);

        App e2 = new App();
        e2.setName("Anita");
        e2.setGender("Female");
        e2.setSalary(52000);

        App e3 = new App();
        e3.setName("Suresh");
        e3.setGender("Male");
        e3.setSalary(60000);

        session.persist(e1);
        session.persist(e2);
        session.persist(e3);

        tx.commit();
        session.close();
        System.out.println(" Employees inserted");

        // ================= RETRIVE =================
        session = sf.openSession();
        App emp = session.find(App.class, 1);

        if (emp != null) {
            System.out.println(" Employee Details");
            System.out.println("ID     : " + emp.getId());
            System.out.println("Name   : " + emp.getName());
            System.out.println("Gender : " + emp.getGender());
            System.out.println("Salary : " + emp.getSalary());
        } else {
            System.out.println(" Employee not found");
        }
        session.close();

        // ================= UPDATE =================
        session = sf.openSession();
        tx = session.beginTransaction();

        emp = session.find(App.class, 1);
        if (emp != null) {
            emp.setSalary(75000);
            tx.commit();
            System.out.println("Employee updated");
        } else {
            tx.rollback();
        }
        session.close();

        // ================= DELETE =================
        session = sf.openSession();
        tx = session.beginTransaction();

        emp = session.find(App.class, 2);
        if (emp != null) {
            session.remove(emp);
            tx.commit();
            System.out.println("Employee deleted");
        } else {
            tx.rollback();
        }
        session.close();

        sf.close();
        System.out.println(" All CRUD operations done");
    }
}
