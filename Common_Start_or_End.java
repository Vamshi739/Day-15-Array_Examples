package com.codegnan.arrays;

public class Common_Start_or_End {
	public static boolean commonStartOrEnd(int[] a, int[] b) {
		if(a.length==0 || b.length==0) {
			
			return false;
		}
		
		return (a[0] == b[0]) || (a[a.length - 1] == b[b.length - 1]);
		
	}



	public static void main(String[] args) {
		int[] a1 = {1, 2, 3};
        int[] b1 = {7, 3};
        System.out.println("Output: " + commonStartOrEnd(a1, b1)); // true

        int[] a2 = {1, 2, 3};
        int[] b2 = {7, 3, 2};
        System.out.println("Output: " + commonStartOrEnd(a2, b2)); // false

        int[] a3 = {1, 2, 3};
        int[] b3 = {1, 3};
        System.out.println("Output: " + commonStartOrEnd(a3, b3)); // true

	}
	
		
	}


