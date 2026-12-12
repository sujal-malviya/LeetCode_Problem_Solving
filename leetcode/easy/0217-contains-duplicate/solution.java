class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> Numbers = new HashSet<>();
        
        for (int num : nums) {
           
            if (!Numbers.add(num)) {
                return true; 
            }
        }
        
        return false;
    }
}