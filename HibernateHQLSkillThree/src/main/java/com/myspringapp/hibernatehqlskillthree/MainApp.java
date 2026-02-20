package com.myspringapp.hibernatehqlskillthree;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        session.beginTransaction();

        // Insert sample data
        session.persist(new Product("Laptop", "Electronics", 60000, 5));
        session.persist(new Product("Mouse", "Electronics", 500, 25));
        session.persist(new Product("Keyboard", "Electronics", 1500, 15));
        session.persist(new Product("Table", "Furniture", 7000, 8));
        session.persist(new Product("Chair", "Furniture", 3000, 12));

        session.getTransaction().commit();

        session.beginTransaction();

        // Sorting Example
        List<Product> products = session.createQuery(
                "FROM Product p ORDER BY p.price ASC", Product.class).list();

        products.forEach(System.out::println);

        session.getTransaction().commit();
        session.close();
        factory.close();
    }
}
