package day38;
import java.io.*;

public class file_handling {

	public static void main(String[] args)throws Exception {
		
		//console based app
		
		
//		FileOutputStream f1=new FileOutputStream("D:\\programming\\aniket\\laptop\\laptop.txt"); //create file 
		
		FileOutputStream f2=new FileOutputStream("D:\\programming\\aniket\\laptop\\laptop1.txt"); //create file 
		
		FileInputStream f1 = new FileInputStream("D:\\programming\\aniket\\laptop\\laptop.txt");
		
		
		
//		String s1 ="Be confidant ";
//		f1.write(s1.getBytes());

		int x;
		while((x=f1.read())!=-1) {
			f2.write((char)x);
		}
		System.out.println("ap");
		
		
	}

}
