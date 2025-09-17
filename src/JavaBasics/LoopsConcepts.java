package JavaBasics;

public class LoopsConcepts {

	public static void main(String[] args) {
		//1>while loop  : disadvantages of while loop : if we dont give the incremental part then it will print it again and again infinite times  (incremental /decremental part)
		
		int z=1;                        //initialization 
		while(z<=100) {System.out.println(z);    //conditional part 
		z=z+1; //
		}

		System.out.println("*************************");
		//2>FOR LOOP
		int k;
		//k++ stands for k+1
		for (k=1;k<=31;k=k+2)  //initialization; conditional part ; incremental or incre/decremental part
		{System.out.println(k);}
			
		for (k=18;k<=180;k=k+18) //table of 18 
		{System.out.println(k);}
		
		System.out.println("--------------------------------------------");
		int r;
		
		for (r=10;r>=1;r--)
		{
			System.out.println(r);
		}
}}
