package com.example.firstUsecase.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="ActiveContacts")
public class ActiveContacts {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer contactid;
	
	@ManyToOne
	@JoinColumn(name="userid")
	private User user;
	
	private String contactname;
	private String contactno;
	private boolean sync;
	
	public ActiveContacts() {
		super();
	}
	public ActiveContacts(Integer contactid, User user, String contactname, String contactno, boolean sync) {
		super();
		this.contactid = contactid;
		this.user = user;
		this.contactname = contactname;
		this.contactno = contactno;
		this.sync = sync;
	}
	public Integer getContactid() {
		return contactid;
	}
	public void setContactid(Integer contactid) {
		this.contactid = contactid;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public String getContactname() {
		return contactname;
	}
	public void setContactname(String contactname) {
		this.contactname = contactname;
	}
	public String getContactno() {
		return contactno;
	}
	public void setContactno(String contactno) {
		this.contactno = contactno;
	}
	public boolean isSync() {
		return sync;
	}
	public void setSync(boolean sync) {
		this.sync = sync;
	}
	@Override
	public String toString() {
		return "ActiveContacts [contactid=" + contactid + ", user=" + user + ", contactname=" + contactname
				+ ", contactno=" + contactno + ", sync=" + sync + "]";
	}
	
	


}
