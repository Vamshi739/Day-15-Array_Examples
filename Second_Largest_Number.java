package com.codegnan.arrays;

public class Second_Largest_Number {
	
	public static int secondlargestnumber(int nums[]) {
		int max1,max2;
		
		if(nums.length < 2) {
			System.out.println("Array must have at least two elements");
			return-1;
			
		}
		if(nums[0] > nums[1]) {
			max1=nums[0];
			max2=nums[1];
			
		}else {
			max1=nums[1];
			max2=nums[0];
			
		}
		
		for(int i=2;i<nums.length;i++) {
			if(nums[i]>max1) {
				max2=max1;
				max1=nums[i];
			}else if (nums[i]>max2&&nums[i] !=max1) {
				max2=nums[i];
			}
		}
		return max2;
	}

	public static void main(String[] args) {
		int[] arr1= {50, 75, 100, 25};
		System.out.println("The second largest number:"+secondlargestnumber(arr1));
		int[] arr2= {120, 80, 90, 60};
		System.out.println("The second largest number:"+secondlargestnumber(arr2));
		int[] arr3= {33, 45, 67, 67, 21};
		System.out.println("The second largest number:"+secondlargestnumber(arr3));
		
		
		

		

	}

}
