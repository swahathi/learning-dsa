////Find the first occurrence of K in a given sorted list.
import java.util.*;
public class Main
{
		

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 1. Get array size
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        
        int[] array = new int[n];
        
        System.out.println("Enter " + n + " sorted integers:");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }
    
        System.out.print("Enter target k: ");
        int k = sc.nextInt();
        
        int result = search(array,k,0,array.length - 1);
        
        if (result == -1) {
            System.out.println("Element " + k + " not found in array.");
        } else {
            System.out.println("Element " + k + " found at index: " + result);
        }}
    public static int search(int [] array,int target,int low,int high){
	    if(low>high){
	        return -1;
	} 
	int mid=(low+high-low)/2;
	
	if(array[mid]==target){
	    return mid;
	}
	if(array[mid]<target){
	   return search(array,target,mid+1,high);
	}
	else{
	    return search(array,target,low,mid-1);
	}}}
    
