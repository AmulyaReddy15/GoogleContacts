package com.example.firstUsecase.dto;

public class ContactResponse {
	 private Integer contactid;
	    private String contactname;
	    private String contactno;
	    private boolean sync;

	    // Constructor
	    public ContactResponse(Integer contactid,
	                           String contactname,
	                           String contactno,
	                           boolean sync) {

	        this.contactid = contactid;
	        this.contactname = contactname;
	        this.contactno = contactno;
	        this.sync = sync;
	    }

// Getters (VERY IMPORTANT for JSON)

public Integer getContactid() {
    return contactid;
}

public String getContactname() {
    return contactname;
}

public String getContactno() {
    return contactno;
}

public boolean isSync() {
    return sync;
}

}
