package JavaBasics;

public class ArrayConcepts {

	public static void main(String[] args) {
		
	//DISADVANTAGES : 
		/* 1.FIXED SIZE : Static array :: to overcome:collections,arraylist, hashtable:::DYNAMIC ARRAY WILL HELP
		 * 2.stores only similar datatypes: to over come we will use : OBJECT ARRAY 
		 */
		
		
		//1DIMENIONAL ARRAY : 
		//1.INT ARRAY
		int a[]=new int[5]; // int a krke fir =new int (size of arry you wants to create)
		/*lowest bound/index --0
	upper bound /index = n-1 (n=size of the array 
	for example size is 10 ------lowest index =0 , upper index=10-1 = 9 ......*/
		
		a[0]=10;
		a[1]=11;
		a[2]=12;
		a[3]=13;
		a[4]=14;
	System.out.println(a[3]);
	System.out.println(a[4]);
	System.out.println(a.getClass().getName());
	//System.out.println(a[6]); //array index out of bond exception : length (5) se zada p ye error ayga 
	
	System.out.println(a.length);  //to find the size or length of the array created here 
	
	//How to print all the values in a array : Always use FOR LOOP :::in case of all ;
	for(int b=0 ;b<a.length;b++)
	System.out.println(a[b]);
	System.out.println("_____________________________________________________________");
	//2.DOUBLE
	
	double s[]= new double[4];
	s[0]=20.65656;
	s[1]=30.2323;
	s[2]=40.1323;
	s[3]=50.353;
	
	System.out.println(s[3]);
	System.out.println(s.length);
	for (int k=0;k<s.length;k++)
		System.out.println(s[k]);
		
	System.out.println("_____________________________________________________________");
	
	//3.CHAR
	char y[]= new char[2];
	y[0]='A';
	y[1]='s';
	System.out.println(y[1]);
	System.out.println(y.length);
	for (int z=0;z<y.length;z++)
		System.out.println(y[z]);
	System.out.println("_____________________________________________________________");
	
	//4.boolean
	boolean g[]= new boolean[1];
	g[0]=true;
	
	//5.string ;;string is not a datatype ; it is a class .
	String t[]= new String[2];
	t[0]="hello priya";
	t[1]="iam here";
	
	System.out.println(g[0]);
	System.out.println(t.length);
	for(int u=0;u<t.length;u++)
		System.out.println(t[u]);
	System.out.println("_____________________________________________________________");

	
	//OBJECT : It is a super class in java used to use array of different data types 
	Object ashu[]=new Object[5];
	ashu[0]='S';
	ashu[1]="subhangani";
	ashu[2]=23;
	ashu[3]=34.333;
	ashu[4]=true;
	System.out.println(ashu[3]);
	System.out.println(ashu.length);
	
	for(int v=0;v<ashu.length;v++)
		System.out.println(ashu[v]);
	
	System.out.println("_____________________________________________________________");
}
	
	
	}


