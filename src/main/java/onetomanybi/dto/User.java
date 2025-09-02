package onetomanybi.dto;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class User {
@Id
private int uid;
private  String name;
private  String email;
private String password;
@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
private List<Playlist> playlist;

public int getUid() {
	return uid;
}
public void setUid(int uid) {
	this.uid = uid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public List<Playlist> getPlaylist() {
	return playlist;
}
public void setPlaylist(List<Playlist> playlist) {
	this.playlist = playlist;
}
@Override
public String toString() {
	return "User [uid=" + uid + ", name=" + name + ", email=" + email + ", password=" + password + ", playlist="
			+ playlist + "]";
}


}
