package com.kodewala.collection3;

import java.util.*;

public class Driver {
	public static void main(String[] args) {
		
		
		/**
		 * @author princ
		 * @since 26thnov 2026
		 * this below is an array list  that has been made inorder to practice the add
		 * method and also to see the impact on the list and how many element are efected 
		 * andaanother reason is also that the impact on the element will be 
		 * deciding factor of use of the afrrylist
		 * is a large data set also soo in conclusion it can be said that
		 * it is good to use the arraylist to get a elemengt becouse of the formuse and the base addreess
		 * that it is using inorder to get the ellement
		 * and that is making it time complexety more less
		 * that is o1 is all type of sineros but its a very bad idea to use
		 * the array list in the to add or remove any element in the array
		 * becouse it will imaction  the alll element in that are in right side of the array on time of removing
		 * and will be impaction alll the element that are on the right sid eof the arry when we try 
		 * to add some element.
		 * so time complexity is 01 in getting the element.
		 * 
		 */
		
		ArrayList<String> arr=new ArrayList<String>();
		
		arr.add("prince");
		arr.add("smriti");
		arr.add("arko");
		arr.add("debasis");
		arr.add("suresh");
		arr.add("rakesh");
		arr.add("pelwinder");
		arr.add("shruti");
		
		System.out.println(arr);
		
		arr.remove(0);
		System.out.println(arr);
		
		
		System.out.println("this is the last line of the programe");
		
	}
	}