package Final;
public class Q3 {
	public static void main(String[] args) {
		String s = "aaabbccddd"; 
		StringBuilder b = new StringBuilder();
		int count= 1;  
		for (int i=1; i<=s.length(); i++) {
			if (i<s.length() && s.charAt(i) == s.charAt(i-1)) {
				count++;
			} 
			else {
				b.append(s.charAt(i-1));
				if (count>1) {
					b.append(count);
				}
				count=1;
			}
		}
		System.out.println(b.toString());
	}
}