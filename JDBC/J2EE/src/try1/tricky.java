package try1;

class classroom{
	static public String aniket() {
		String s="aniket";
		
		return s;
	}
}
public class tricky {

	public static void main(String[] args) {
		
		String s1="aniket";
		
		String a=classroom.aniket();
		
		if(s1.equals(a)) {

		System.out.println("true");
	}
	else {
		System.out.println("false");
	}
	}

}
