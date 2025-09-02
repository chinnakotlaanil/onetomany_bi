package onetomanybi.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Playlist {
@Id
private int pid;
private String pname;
private int noOfsongs;
@ManyToOne(cascade = CascadeType.ALL)
 User user;
public int getPid() {
	return pid;
}
public void setPid(int pid) {
	this.pid = pid;
}
public String getPname() {
	return pname;
}
public void setPname(String pname) {
	this.pname = pname;
}
public int getNoOfsongs() {
	return noOfsongs;
}
public void setNoOfsongs(int noOfsongs) {
	this.noOfsongs = noOfsongs;
}
public User getUser() {
	return user;
}
public void setUser(User user) {
	this.user = user;
}
@Override
public String toString() {
	return "Playlist [pid=" + pid + ", pname=" + pname + ", noOfsongs=" + noOfsongs + ", user=" + user + "]";
}

}
