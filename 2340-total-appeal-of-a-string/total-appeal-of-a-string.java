
class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long current = 0;
        long answer = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            current += i - last[ch - 'a'];

            answer += current;

            last[ch - 'a'] = i;
        }

        return answer;
    }
}
