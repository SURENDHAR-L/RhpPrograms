
import java.util.*;

class ConcatenatedWords {
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        Set<String> set = new HashSet<>();
        for (String w : words) set.add(w);

        List<String> ans = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            String s = words[i];
            int n = s.length();

            int[] dp = new int[n + 1];
            dp[0] = 1;

            for (int si = 0; si < n; si++) {
                if (dp[si] != 1) continue;

                for (int ei = si; ei < n; ei++) {
                    if (ei - si + 1 < n && set.contains(s.substring(si, ei + 1))) {
                        dp[ei + 1] = 1;
                    }
                }
            }

            if (dp[n] == 1) {
                ans.add(s);
            }
        }

        return ans;
    }
}
