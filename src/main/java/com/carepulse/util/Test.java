package com.carepulse.util;


import java.util.*;
import java.util.HashMap;
public class Test{
	public static int[] twoSum(int[] nums, int target) {
		HashMap<Integer,Integer> map = new HashMap<>();

        int[] result = new int[2];
        int n = nums.length;
        for(int i = 0;i < n; i++){
           map.put(nums[i], i);
        }
        for(int i = 0; i <n; i++){
            if(map.containsKey(target - nums[i])){
                int n1 = map.get(target - nums[i]);
                int n2 = i;
                if( n1 == n2){
                    continue;
                }
                return new int[] {n1, n2};
            }
        }
        return result;
	}
	public static void segregateElements(int[] arr) {
		List<Integer> list = new ArrayList<>();
		int n = arr.length;
		int idx = 0;
		for(int i = 0; i < n; i++) {
			if(arr[i] < 0) {
				list.add(arr[i]);
			}else {
				arr[idx++] = arr[i];
			}
		}
		for(int i = idx; i < n; i++) {
			arr[i] = list.get(i- idx);
		}
	}
	public static void rotate(int[] arr, int k) {
		int n = arr.length;
		int[] copy = Arrays.copyOf(arr, n);
		for(int i = 0; i< n; i++) {
			int temp = (i + k) % n;
			arr[temp ] = copy[i];
		}
		
		System.out.println("Array after rotation : ");
		for(int i : arr) {
			System.out.print(i +" ");
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter n :" );
		int n = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter arr : ");
		String input = sc.nextLine();
		String[] parts = input.trim().split("\\s+");
		int[] arr = new int[parts.length];
		if(parts.length != n) {
			System.out.println("enter correct array ");
			sc.close();
			return;
		}
		for (int i = 0; i < parts.length; i++) {
		    arr[i] = Integer.parseInt(parts[i]);
		}
		for(int i : arr) {
			System.out.print(i + " ");
		}
		
		twoSum(arr, 3);
		
		System.out.println("After segregateElements");
		for(int i : arr) {
			System.out.print(i + " ");
		}
		sc.close();
	}
}