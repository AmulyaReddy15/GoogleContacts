package com.example.firstUsecase.dto;

public class ContactRequest {
    private String contactname;
    private String contactno;
    private boolean sync;
    
	public ContactRequest() {
		super();
	}

	public ContactRequest(String contactname, String contactno, boolean sync) {
		super();
		this.contactname = contactname;
		this.contactno = contactno;
		this.sync = sync;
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
    
    

}
