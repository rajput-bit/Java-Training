package JavaBasics;

public class StringConcateination {

	public static void main(String[] args) {
		int y=25;
		int z=35;
		
		String a="Hello how are you";   //string in double quotes always 
		String b="Im fine ";
		
				
	System.out.println(y+z);     //println is used to give a new line for next excution
	
	System.out.println(a+b);   // + sign is concateination operator 

	System.out.println(y+z+a+b); // we can add string and integers together  ::left to right execution always 
	
	System.out.println(a+b+y+z);  // no addition of y and z :: Hello how are youIm fine 25 + 35 
	
	System.out.println(a+b+(y+z));
	System.out.println("helloo world coming");
	
	System.out.println(a+z+b+y);
	System.out.println("the value of sum of y and z is :"+(y+z));
	System.out.println("the value of a is:"+a);
	}

}
