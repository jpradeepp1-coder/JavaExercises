package arrays;

import java.util.ArrayList;

public class TwoDArray {

	public static void main(String[] args) {
		
		int[][] arr = {{1,2,3,4},
					   {5,6,7,8},
					   {9,10,11,12},
					   {13,14,15,16}
					   };
		ArrayList<Integer> result = new ArrayList<Integer>();
		
		//print first row
		
		int r=0;
		int c=0;
		
		for(int i=r; i<arr.length;i++) {
		result.add(arr[r][i]);	
		}
		
		//print last column
		c = arr[0].length-1;
		for(int i=1;i<arr.length;i++) {
			result.add(arr[i][c]);
		}
		
		//print bottom line[15,14,13]
		r=arr.length-1;
		for(int i=arr[0].length-2;i>=0;i--) {
			result.add(arr[r][i]);
		}
		
		//print first column from bottom to top [9,5]
		c=0;
		for(int i=arr.length-2;i>0;i--) {
			result.add(arr[i][c]);
		}
		System.out.println(result);
	}
}