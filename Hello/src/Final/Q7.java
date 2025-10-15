package Final;
import java.util.Scanner;
public class Q7 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = s.nextInt();
		}	
		for(int i=0;i<arr.length;i++) {
			int count=0;
			for(int j=0;j<i;j++) {
				if(arr[i]==arr[j]) {
					count++;
				}
			}
			if(count==0) {
				System.out.println(arr[i]+" ");
			}
		}
	}
}

