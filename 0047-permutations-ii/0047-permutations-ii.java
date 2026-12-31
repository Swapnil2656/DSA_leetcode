class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        solve(nums, new ArrayList<>(), new boolean[nums.length]);
        return ans;   
    }
    void solve(int[] nums, List<Integer> list,boolean[] used){
        if(list.size() == nums.length){
            List<Integer> temp = new ArrayList<>(list);
            if(!ans.contains(temp)){
                ans.add(temp);
            }
            return ;
        }
        for(int i = 0; i < nums.length; i++){
            if(used[i]) continue;
            used[i] = true;
            list.add(nums[i]);
            solve(nums,list,used);
            list.remove(list.size()-1);
            used[i] = false;
        }
    }
}