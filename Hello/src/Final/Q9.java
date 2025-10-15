package Final;
public class Q9 {
	    public static void main(String[] args) {
	        int[] arr = {2, 3, 7, 8, 10};
	        int start = 2, end = 10;
	        int index = 0;
	        for (int i = start; i <= end; i++) {
	            if (index < arr.length && arr[index] == i) {
	                index++;
	            } else {
	                System.out.print(i + " ");
	            }
	        }
	    }
	}

