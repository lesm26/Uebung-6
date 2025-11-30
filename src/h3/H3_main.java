package h3;

import java.util.Arrays;

public class H3_main {

	public static void main(String[] args) {
		
		int[] a = {1, 2, 3};
		int[] b = {1, 2, 4};
		int[] c = {1, 3, 2};
		int[] d = {1,2};
		int[] e = {1, 2, 3};
		int[] f = {1, 1, 2};
		
		System.out.println(compareArraysVal(a, b));
		System.out.println(compareArraysVal(a, c));
	    System.out.println(compareArraysVal(a, d));
	    System.out.println(compareArraysVal(a, e));
	    System.out.println(compareArraysVal(a, f));
	    System.out.println(compareArraysVal(a, a));
	
	}
	
public static boolean compareArraysVal(int[] a, int[] b) {
	if(a.length != b.length) {
		return false; }
	
	int[] Asorted = a.clone();
	int[] Bsorted = b.clone();
	
	Arrays.sort(Asorted);
	Arrays.sort(Bsorted);
	
	for(int i = 0; i < Asorted.length; i++) {
		if(Asorted[i] != Bsorted[i]) {
		return false;	}
		
		}
	return true;
	}
}
