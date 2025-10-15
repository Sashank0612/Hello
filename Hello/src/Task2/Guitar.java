package Task2;
public class Guitar implements Playable,anirudh {
	 public void play() {
	        System.out.println("Playing guitar");
	    }
	 public void sing() {
		 System.out.println("hey hey!");
	 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Guitar g = new Guitar();
        g.play();
        g.sing();
	}

}


interface Playable{
	void play(); 
	}
interface anirudh{
	void sing();
}

