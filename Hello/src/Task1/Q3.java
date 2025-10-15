package Task1;

public class Q3 {
	public static void main(String[] args) {
		String lang="Jeva";
		System.out.println("enter a string:"+lang);
		
		System.out.println(lang.substring(0,1)+lang.substring(lang.length()-1));
		if(lang.length()>0) {
			char first = lang.charAt(0);
			char last = lang.charAt(lang.length() - 1);
			System.out.println("Output: " + first + last);
		} 
		else {
			System.out.println("string is empty");
		}
	}
}


