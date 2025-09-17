package JavaBasics;



public class IfElseCondition {

	public static void main(String[] args) {
     int a=25;
     int b=35;
     
     if(a>b){
    	 System.out.println("A is greater than b");
    	 }
     else {System.out.println("b is greater than a ");}
	// OPERATORS: <>, ==,
     // == are comparing operators :when we need to check between a and b  
     // if we write a=b ; that means that assigning value of b into a 
     
    if(a==b) {System.out.println("a and b are equal values");
	}else {System.out.println("both are not equal");}
    
    int a1=4120;
    int b1=1420;
    int c1=1280;
    
    if (a1>b1 & a1>c1) {System.out.println("a1 is the greatest"); //false & false --false 
    }                                                             //false & true -- false 
    else if (b1>a1 & b1>c1) {System.out.println("b1 is the greatest ");} //nested if else 
    else if (a1==b1 & b1==c1) {System.out.println("all are equal values");}
    else {System.out.println("c1 is the greatest");}
    

	
    int c=132;
    int f=132;
	
	if (c>=f) {System.out.println("c is greater or equal to f");}
	else {System.out.println("f is greater than c");}
}
}
