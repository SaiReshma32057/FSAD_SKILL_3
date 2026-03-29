
	package com.klu.skill3;

	import org.hibernate.Session;
	import org.hibernate.SessionFactory;
	import org.hibernate.cfg.Configuration;
	import com.klu.skill2.model.Product;

	import java.util.List;

	public class HQLQueries {

	    public static void main(String[] args) {

	        SessionFactory factory = new Configuration()
	                .configure()
	                .addAnnotatedClass(Product.class)
	                .buildSessionFactory();

	        Session session = factory.openSession();

	        try {
	            session.beginTransaction();

	            // 1. Sort by price ASC
	            System.out.println("Price ASC:");
	            List<Product> asc = session.createQuery(
	                    "from Product p order by p.price asc", Product.class).getResultList();
	            asc.forEach(p -> System.out.println(p.getName() + " - " + p.getPrice()));

	            // 2. Sort by price DESC
	            System.out.println("\nPrice DESC:");
	            List<Product> desc = session.createQuery(
	                    "from Product p order by p.price desc", Product.class).getResultList();
	            desc.forEach(p -> System.out.println(p.getName() + " - " + p.getPrice()));

	            // 3. Sort by quantity (highest first)
	            System.out.println("\nQuantity DESC:");
	            List<Product> qty = session.createQuery(
	                    "from Product p order by p.quantity desc", Product.class).getResultList();
	            qty.forEach(p -> System.out.println(p.getName() + " - " + p.getQuantity()));

	            // 4. Pagination (first 3)
	            System.out.println("\nFirst 3 Products:");
	            List<Product> first3 = session.createQuery("from Product", Product.class)
	                    .setFirstResult(0)
	                    .setMaxResults(3)
	                    .getResultList();
	            first3.forEach(p -> System.out.println(p.getName()));

	            // 5. Pagination (next 3)
	            System.out.println("\nNext 3 Products:");
	            List<Product> next3 = session.createQuery("from Product", Product.class)
	                    .setFirstResult(3)
	                    .setMaxResults(3)
	                    .getResultList();
	            next3.forEach(p -> System.out.println(p.getName()));

	            // 6. Count total products
	            Long total = session.createQuery(
	                    "select count(p) from Product p", Long.class).getSingleResult();
	            System.out.println("\nTotal Products: " + total);

	            // 7. Count where quantity > 0
	            Long available = session.createQuery(
	                    "select count(p) from Product p where p.quantity > 0", Long.class).getSingleResult();
	            System.out.println("Available Products: " + available);

	            // 8. Min & Max price
	            Object[] minMax = (Object[]) session.createQuery(
	                    "select min(p.price), max(p.price) from Product p")
	                    .getSingleResult();

	            System.out.println("Min Price: " + minMax[0]);
	            System.out.println("Max Price: " + minMax[1]);

	            // 9. LIKE (starts with P)
	            System.out.println("\nStarts with P:");
	            List<Product> like = session.createQuery(
	                    "from Product p where p.name like 'P%'", Product.class).getResultList();
	            like.forEach(p -> System.out.println(p.getName()));

	            // 10. Price range
	            System.out.println("\nPrice between 500 and 2000:");
	            List<Product> range = session.createQuery(
	                    "from Product p where p.price between 500 and 2000", Product.class).getResultList();
	            range.forEach(p -> System.out.println(p.getName()));

	            session.getTransaction().commit();

	        } finally {
	            session.close();
	            factory.close();
	        }
	    }
	}
