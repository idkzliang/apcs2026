
/**
 * Write a description of class Arraydrive here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArrayToolbox
{
    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1)
                System.out.print(", ");
        }
        System.out.print("]");
    }
    
    //Add nomus to every element of grades , capping any scores at 100
    public static void curveScore(int[] grades, int bonus) {
        for(int i=0; i < grades.length; i++){
            grades[i] += bonus;
            if (grades[i] > 100)
                grades[i] = 100;
            
        }
    }
    
    // Work on ANY array (sorted or unsorted)
    //Worst care - O(n) - Linear Time - Inspect All elements
    public static int linearSearch(int[] arr, int target){
        for (int i = 0; i<arr.length; i++){
            if (arr[i] == target)
                return i; // Immediately exit upon first match
        }
        return -1;//target was not found
    }
    
    // PRECONDITION; arr MUST be sorted n ascending order
    public static int binarySearch (int[] arr, int target){
        int low = 0;
        int high = arr.length - 1;
        
        while(low <= high){
            int middle = (low + high)/2;
            
            if (arr[middle] == target)
                return middle;
            else if(target < arr[middle])
                high = middle - 1;// Eliminate the upper half
            else
                low=middle + 1;// Eliminate the loer half
        }
        
        return -1;
    }
}
