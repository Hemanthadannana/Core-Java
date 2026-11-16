package com.arrays;

public class reverseArrayObject {

	public static void main(String[] args) {
		Object [] arr = {10, new Object[] {40,30,20},70,new Object[] {60,50},90};
		
		 int start = 0;
		 int end = arr.length-1;
		 Object temp = 0;
		 while(start < end) {
			 temp = arr[start];
			 arr[start] = arr[end];
			 arr[end] = temp;
			 
			 start++;
			 end--;
		 }
		 
		 //inner object values
		 for(Object n:arr) {
			 
			 if(n instanceof Object[]) {
				 
				 Object[] inner = (Object[]) n;
				 int s = 0;
				 int e = inner.length-1;
				 
				 
				 while(s < e) {
					 temp = inner[s];
					 inner[s] = inner[e];
					 inner[e] = temp;
					 s++;
					 e--;
				 }
				 
			 }
		 }
		 
		 
		 //print values
		  for (Object n : arr) {

	            if (n instanceof Object[]) {

	                Object[] inner = (Object[]) n;

	                for (Object x : inner) {
	                    System.out.print(x + " ");
	                }

	                System.out.println();

	            } else {

	                System.out.println(n);
	            }
	        }
		 
		
		 
		 
		 
	}

}
