import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int len = nums.length;
        for(int i=0; i<len; i++){
          map.put(nums[i], i);
        }
        int rem=Integer.MIN_VALUE;
        for (int i=0; i<len; i++){
          rem = target - nums[i];
          if (map.containsKey(rem) && i!=map.get(rem)){
            return new int[] {i, map.get(rem)};
          }
        }
        return new int[] {-1,-1};
    }
}