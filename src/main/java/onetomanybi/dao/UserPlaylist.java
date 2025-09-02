package onetomanybi.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import onetomanybi.dto.User;

public class UserPlaylist {
	
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("dev");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveuser(User user) {
		entityTransaction.begin();
		entityManager.persist(user);
		entityTransaction.commit();	
	}
	
	public void updateUser(int uId, String newName) {
	    entityTransaction.begin();
	    User user = entityManager.find(User.class, uId);
	    if (user != null) {
	        user.setName(newName);
	        entityManager.merge(user);
	        System.out.println("user updated successfully");
	    } else {
	        System.out.println("user not found");
	    }
	    entityTransaction.commit();
	}
	
 public void displayUser(int uId) {
	    User user = entityManager.find(User.class, uId);
	      if (user != null) {
	        System.out.println("User ID: " + user.getUid());
	        System.out.println("Name: " + user.getName());
	        System.out.println("Email: " + user.getEmail());
	        System.out.println("Password: " + user.getPassword());

	        System.out.println("Playlists:");
	        user.getPlaylist().forEach(p -> {
	            System.out.println("   Playlist ID: " + p.getPid());
	            System.out.println("   Name: " + p.getPname());
	            System.out.println("   No of Songs: " + p.getNoOfsongs());
	            
	        });
	    } else {
	        System.out.println("User not found!");
	    }
	}
 
 
 

	
 public boolean deleteUser(int id) {
     User user = entityManager.find(User.class, id);
     if (user != null) {
    	 entityTransaction.begin();
         entityManager.remove(user);
         entityTransaction.commit();
         return true;
     }
     return false;

	


	
}
}
