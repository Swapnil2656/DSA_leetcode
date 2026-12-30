class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        solve(1, k, n, new ArrayList<>());
        return ans;
    }
    void solve(int start, int k, int n, List<Integer> list) {
        if (k == 0 && n == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }
        if (k == 0 || n <= 0 || start > 9) return;
        list.add(start);
        solve(start + 1, k - 1, n - start, list);
        list.remove(list.size() - 1);
        solve(start + 1, k, n, list);
    }
}