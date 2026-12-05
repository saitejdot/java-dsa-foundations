public class ArrayInsert {
    public static void main(String[] args) {
        // Array of capacity 6, currently holding 5 elements
        int[] arr = {10, 20, 30, 40, 50, 0}; 
        int currentSize = 5; 
        
        int elementToInsert = 25;
        int targetIndex = 2; // Insert between 20 and 30

        // 1. Shift elements to the right
        for (int i = currentSize - 1; i >= targetIndex; i--) {
            arr[i + 1] = arr[i];
        }

        // 2. Insert the new element
        arr[targetIndex] = elementToInsert;
        currentSize++; 

        // Result: [10, 20, 25, 30, 40, 50]
    }
}
