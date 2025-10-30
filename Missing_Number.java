package com.codegnan.arrays;

public class Missing_Number {
	
	public static int missingnumber(int nums[]) {
		int sum = 0;
		for(int i=0;i<nums.length;i++) {
			sum=sum+nums[i];
		}
		int n = nums.length+1;
		int expectedsum=n*(nums[0]+nums[nums.length-1]) / 2;
		int missingnumber = expectedsum-sum;
		return missingnumber;
		
	}

	public static void main(String[] args) {
		int[] arr1= {1,3,4,5};
		System.out.println("The missing number:"+missingnumber(arr1));
		int[] arr2= {2,3,5,6};
		System.out.println("The missing number:"+missingnumber(arr2));
		int[] arr3= {10,12,13,14,15};
		System.out.println("The missing number:"+missingnumber(arr3));

	}

}
