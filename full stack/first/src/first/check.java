package first;

public class check {

	public static void main(String[] args) {
		Avm avm = new Avm();
		System.out.println(avm.add());
		avm.hello();
		avm.codetantra("manasa");
		System.out.println(avm.Salary(6f));
	}

}
class Avm{
	int add() {
		return 12+12;
		
	}
		void hello() {
			System.out.println("hello");
	}
		void codetantra(String name) {
			System.out.println("hello" + name +", Welcome to codetantra");
		}
		String Salary(float Salary1) {
			return "ur Salary is "+ Salary1;
			
			
		}
}
