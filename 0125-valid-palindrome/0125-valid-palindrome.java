class Solution {
    public boolean isPalindrome(String s) {
        String lower = s.toLowerCase();
        int low=0;
        int high=lower.length()-1;
        while(low<high){
            while (low < high && !Character.isLetterOrDigit(lower.charAt(low))){
                low++;
            }
            while (low < high && !Character.isLetterOrDigit(lower.charAt(high))){
                high--;
            }
            if(lower.charAt(low) != lower.charAt(high)){
               return false;
            }
            low++;
            high--;
            
        }
        return true;
    }
}