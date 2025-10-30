package com.codegnan.arrays;

public class Total_Marks {
	
	 public static int findTotalMarks(int[] marks) {
	        int total = 0;
	        for (int mark : marks) {
	            total += mark; 
	        }
	        return total;
	    }

	    public static void main(String[] args) {
	        int[] test1 = {1, 2, 3};
	        int[] test2 = {5, 11, 2};
	        int[] test3 = {7, 0, 0};

	        System.out.println(findTotalMarks(test1));
	        System.out.println(findTotalMarks(test2)); 
	        System.out.println(findTotalMarks(test3)); 
	    }
	}

	

	


