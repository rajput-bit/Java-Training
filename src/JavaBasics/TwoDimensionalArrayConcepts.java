package JavaBasics;

public class TwoDimensionalArrayConcepts {

	public static void main(String[] args) {
		String A[][]= new String[3][4];
		System.out.println(A.length);       //will give the length of the row  ; total row=3
		System.out.println(A[0].length);    // will give the length of the column  ; total column =4
		//ROW1 , ALL COLUMNS 
		A[0][0]="a"; //will go row wise 
		A[0][1]="b"; //firstly it will complete row 0 with all the columns and then move to the next row.
		A[0][2]="c";
		A[0][3]="d";
		
		//ROW2 , ALL COLUMNS 
		A[1][0]="a1";
		A[1][1]="b1";
		A[1][2]="c1";
		A[1][3]="d1";
		
		//ROW3 , ALL COLUMNS 
		A[2][0]="a2";
		A[2][1]="b2";
		A[2][2]="c2";
		A[2][3]="d2";
		
		System.out.println(A[2][1]);
        System.out.println(A[0][2]);
        System.out.println(A[2][3]);

        //print all values of  2d array 
        // 1st time : row=0 , column 1-->then print ; firse row-0 , column 2 print ....so on 
        //2nd time : row=1, column 1-->then print ; firse row-0 , column 2 print ....so on
        //3rd time : row=2 ,  column 1-->then print ; firse row-0 , column 2 print ....so on
        
        for(int row=0;row<A.length;row++) {
        for(int column=0;column<A[0].length;column++)
        	System.out.println(A[row][column]);
	}

	}}
