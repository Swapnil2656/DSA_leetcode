class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
    List<List<Integer>>ans = new ArrayList<>();
    List<Integer>sub = new ArrayList<>();
     Arrays.sort(nums);
       helper(nums,ans, sub, 0);
       return ans; 
        
    }

    public void helper(int[] nums, List<List<Integer>>ans, List<Integer> sub, int i){
       if(i== nums.length){
        ans.add(new ArrayList<>(sub));
        return;
       }
       // take call
       sub.add(nums[i]);
       helper(nums,ans, sub,i+1);

       sub.remove(sub.size()-1);
       // not take
      
      while(i<nums.length-1 && nums[i]==nums[i+1]){ // to remove dubplicate element -> it will result in dublicate subset
        i++;
      }
       helper(nums, ans,sub, i+1);
    }
}
