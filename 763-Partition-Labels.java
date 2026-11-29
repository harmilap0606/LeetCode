class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> res = new ArrayList<>();
        int[] freq = new int[26];
        boolean[] is = new boolean[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int start = 0;
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            freq[idx]--;
            is[idx] = true;

            if (allFinished(is, freq)) {
                res.add(i - start + 1);
                start = i + 1;
                is = new boolean[26]; // fresh empty box for the next part
            }
        }

        return res;
    }

    // Returns true ONLY if every letter seen in the current part has 0 left
    private boolean allFinished(boolean[] is, int[] freq) {
        for (int j = 0; j < 26; j++) {
            if (is[j] && freq[j] > 0) {
                return false; // found a letter that still appears later!
            }
        }
        return true; // every letter in our current part has 0 left
    }
}