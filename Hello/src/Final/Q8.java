package Final;
public class Q8 {
	public static void main(String[] args) {
		String s = "aaabbc";
		StringBuilder b = new StringBuilder();
		int count = 1;
		for (int i=1; i <= s.length(); i++) {
			if (i<s.length() && s.charAt(i) == s.charAt(i-1)) {
				count++;
			}
			else {
				b.append(count).append(s.charAt(i-1)).append("&");
				count = 1; 
			}
		}
		System.out.println(b.toString());
	}
}

