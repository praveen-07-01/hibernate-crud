package com.klh.hibernate.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klh.hibernate.entity.Product;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // 1️⃣ INSERT Multiple Records
        Product p1 = new Product("Laptop", "Dell i7", 75000, 10);
        Product p2 = new Product("Mobile", "Samsung S23", 60000, 15);

        session.save(p1);
        session.save(p2);

        tx.commit();
        session.close();

        // 2️⃣ RETRIEVE
        session = factory.openSession();
        Product product = session.get(Product.class, 1);
        System.out.println("Product Name: " + product.getName());
        session.close();

        // 3️⃣ UPDATE
        session = factory.openSession();
        tx = session.beginTransaction();

        Product updateProduct = session.get(Product.class, 1);
        updateProduct.setPrice(80000);

        session.update(updateProduct);
        tx.commit();
        session.close();

        // 4️⃣ DELETE
        session = factory.openSession();
        tx = session.beginTransaction();

        Product deleteProduct = session.get(Product.class, 2);

        if (deleteProduct != null) {
            session.delete(deleteProduct);
            System.out.println("Product deleted successfully");
        } else {
            System.out.println("Product not found. Cannot delete.");
        }

        tx.commit();
        session.close();

        factory.close();
    }
}