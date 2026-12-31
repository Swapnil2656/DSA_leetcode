class Solution {
    List<String> ans = new ArrayList<>();

    public List<String> letterCasePermutation(String s) {
        solve(s.toCharArray(), 0);
        return ans;
    }
    void solve(char[] ch, int index) {
        if (index == ch.length) {
            ans.add(new String(ch));
            return;
        }
        if (Character.isLetter(ch[index])) {
            ch[index] = Character.toLowerCase(ch[index]);
            solve(ch,index+1);
            ch[index] = Character.toUpperCase(ch[index]);
            solve(ch,index+1);
        } else {
            solve(ch,index+1);
        }
    }
}