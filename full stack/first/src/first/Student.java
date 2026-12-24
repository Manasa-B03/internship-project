package first;

public class Student {

    protected int rollnumber = 8;
  protected String name = "manasa";
   protected String email;
   private boolean isAttendance;
     protected String password;
    
     
    void setAttendance(boolean flag) {
    	isAttendance = flag;
    	System.out.println("trainer assigned attendance");
    }
    
    
    public Student() {
    	System.out.println("constructor");
    }
    
   protected void Checking() {
    	System.out.println("checking");
    	
    }
  protected void Checking2() {
    	Checking();
    }


public char[] getAttendance() {
	return null;
}


public int getRollnumber() {
	return rollnumber;
}


public void setRollnumber(int rollnumber) {
	this.rollnumber = rollnumber;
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


public boolean isAttendance() {
	return isAttendance;
}
	}



