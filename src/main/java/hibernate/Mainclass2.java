package hibernate;

import java.util.*;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
public class Mainclass2 {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("abc");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		
		//inserting the book
		Book book1 =new Book(1,"GET INTO IT",2000);
		Book book2 = new Book(2,"EVEN PLAN CAN FALL DOWN",1000);
		Book book3 =new Book(3,"COMEBACK",2500);
		List<Book>books=Arrays.asList(book1,book2,book3);
		Author author = new Author(1,"jethro", books);
	et.begin();
////		em.persist(book1);
////		em.persist(book2);
////		em.persist(book3);
		em.persist(author);
		et.commit();
		
		
		//finding author
		
//		Author author1 =em.find(Author.class, 1);
//		System.out.print(author);
		
		//finding the books using id
		
//		Book book=em.find(Book.class, 1);
//		System.out.println(book);
		
		// adding another book
		
//		Book book4 = new Book(4,"FINDING THE SOLUTION",1500);
//		Author authorr =em.find(Author.class, 1);
//		authorr.getBooks().add(book4);
//		
//		et.begin();
//		em.persist(book4);
//		em.merge(authorr);
//		et.commit();
		
		//remove the paticular book 
		
		
//		Author authorrr= em.find(Author.class,1);
//		Book bookk =em.find(Book.class, 1);
//		authorrr.getBooks().remove(book1);
//		et.begin();
//		em.merge(authorrr);
//		et.commit();
		
		// adding another author for removed book
		
		
//		Book boook =em.find(Book.class,1);
//		List<Book> booknew= Arrays.asList(boook);
//		Author authornew =new Author(2,"jaikumar",booknew);
//		authornew.getBooks().add(boook);
//		et.begin();
//		em.persist(authornew);
//		et.commit();
		
//		
//		Author author1 =em.find(Author.class, 1);
//		for(Book b:author.getBooks()) {
//			if(b.getCost()==4000) {
//				b.setCost(2000);
//				et.begin();
//				em.merge(author1);
//				et.commit();
//				
//			}
//		}
//		et.begin();
//		em.merge(author1);
//		et.commit();
		
//		Author author1 =em.find(Author.class, 1);
//		List<Book> book = author1.getBooks();
//		Book tobeupdated=null;
//		for(Book b:book) {
//			if(b.getCost()==2000) {
//				tobeupdated=b;
//				
//			}
//		}
//		tobeupdated.setCost(4000);
//		et.begin();
//		em.merge(tobeupdated);
//		et.commit();
//		
		
	}
	
	

}
