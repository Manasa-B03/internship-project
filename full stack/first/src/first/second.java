
package first;

public class second {

	public static void main(String[] args) {
		Pubg p = new Pubg();
		Freefire f = new Freefire();
		Bgmi b = new Bgmi();
		p.killing();
		p.saving();
		p.Players();
		p.killing();
		p.saving();
		p.killing();
		p.Maps();
		p.saving();
		f.headshot();
		b.headshot();
		b.killing();
		
}
}
class Pubg{
	int weapons = 10;
	int maps = 32;
	int players = 200;
	int count;
	int savedCount;
	
	 void killing() {
		 count++;
		 System.out.println("no of kills "+count);
	 }
	void saving() {
		 count++;
		 System.out.println("no of saved persons "+count);
	 }
void Players() {
	 count++;
	 System.out.println("no of players "+count);
}
void Maps() {
	 count++;
	 System.out.println("no of maps "+count);
}
void weapons() {
	 count++;
	 System.out.println("no of weapons "+count);
}
}
class Freefire extends Pubg{
	int headshot = 10;
	int count;
	
	void headshot() {
		 count++;
		 System.out.println("no of headshot "+count);
	}
}
class Bgmi extends Freefire{
	int Guns = 10;
	int count;
	
	void guns() {
		 count++;
		 System.out.println("no of guns "+count);
	}
}


