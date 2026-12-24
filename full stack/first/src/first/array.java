package first;
import java.util.Scanner;
public class array {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int r = s.nextInt();
		int c = s.nextInt();
		int arr[][] = new int[r][c];
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				arr[i][j]=s.nextInt();
			}
		}
		int transpose[][] = new int[c][r];
       for(int i = 0; i < r; i++) {
			for(int j = 0; j < c; j++) {
				transpose[j][i]=arr[i][j];
			}
       }
       for(int i = 0; i < c; i++) {
			for(int j = 0; j < r; j++) {
				System.out.println(transpose[i][j]);
			}
           System.out.println();
           
           
           
           }
}
}