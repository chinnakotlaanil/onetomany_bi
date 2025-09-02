package onetomanybi.controller;

import java.util.ArrayList;
import java.util.List;

import onetomanybi.dao.UserPlaylist;
import onetomanybi.dto.Playlist;
import onetomanybi.dto.User;

public class Controller {

 public static void main(String[] args) {
		UserPlaylist dao= new UserPlaylist();
		
		User user= new User();
		user.setUid(1);
		user.setName("anil");
		user.setEmail("chinna@34");
		user.setPassword("123@22");
		
		
		
		Playlist plylist=new Playlist();
		plylist.setPid(101);
		plylist.setPname("anil");
		plylist.setNoOfsongs(1);
		
		Playlist plylist1=new Playlist();
		plylist1.setPid(102);
		plylist1.setPname("kumar");
		plylist1.setNoOfsongs(2);
		
		Playlist plylist2=new Playlist();
		plylist2.setPid(103);
		plylist2.setPname("chinna");
		plylist2.setNoOfsongs(3);
		
		Playlist plylist3=new Playlist();
		plylist3.setPid(104);
		plylist3.setPname("kotla");
		plylist3.setNoOfsongs(4);
		
		List<Playlist> playlist =new ArrayList<>();
		playlist.add(plylist);
		playlist.add(plylist1);
		playlist.add(plylist2);
		playlist.add(plylist3);
		
		user.setPlaylist(playlist);
		 for (Playlist p : playlist) {
	            p.setUser(user);  // <-- important for ManyToOne
	        }
//		 dao.saveuser(user);
//		 dao.updateUser(1, "kalki");
//	    dao.displayUser(1);
		 
//		 dao.deleteUser(1);
		 
	}

}
