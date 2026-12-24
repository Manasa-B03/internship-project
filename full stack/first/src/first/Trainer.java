package first;

public class Trainer extends Student{
	public static void main(String[] args) {
	   Student manasa = new Student();
	   manasa.email = "manasa21@gmail.com";
		manasa.password = "121";
		manasa.setAttendance(true);
		System.out.println(manasa.getAttendance());
	
		System.out.println(manasa.email);
		System.out.println(manasa.password);
		manasa.Checking();
	}

}
