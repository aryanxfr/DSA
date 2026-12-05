class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] arr = new int[128]; 
        // initialize an array with all where all elements will be 0.
        int maxlength = 0;
        int left = 0;
        for (int i = 0; i < s.length(); i++) {
            // Now iterate through the string by storing each element one by one in a character
            char c = s.charAt(i);
            // Now check if at the characters index is greater than left which is our initial window for non repeating character.
            // So if it is greater than left this means the element is already been seen before so update the value of the left to that elements value
            if (arr[c] > left) {   
                left = arr[c];      
            }
            // If we are seeing the element first time then update the maxLength value.
            maxlength = Math.max(maxlength, i - left + 1); 
            // update the value of the current element .
            arr[c] = i + 1;        
        }
        return maxlength;
    }
}
