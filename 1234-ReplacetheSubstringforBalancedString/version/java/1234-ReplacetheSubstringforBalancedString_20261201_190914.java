// Last updated: 12/1/2026, 7:09:14 PM
1class Solution {
2    public int balancedString(String s) {
3        int n = s.length();
4        int k = n / 4; // each char must appear exactly k times
5        int[] count = new int[128]; // ASCII based freq array
6        // count frequency of each char using normal for loop
7        for (int i = 0; i < n; i++) {
8            char c = s.charAt(i);
9            count[c]++;
10        }
11        // already balanced?
12        if (count['Q'] == k && count['W'] == k && count['E'] == k && count['R'] == k) {
13            return 0;
14        }
15        int left = 0, minLen = n;
16        for (int right = 0; right < n; right++) {
17            count[s.charAt(right)]--; // expand window
18            // check if outside window part is valid
19            while (left<n && count['Q']<=k && count['W']<=k &&count['E']<=k && count['R']<=k) {
20                minLen = Math.min(minLen, right - left + 1);
21                count[s.charAt(left)]++; // shrink from left
22                left++;
23            }
24        }
25        return minLen;
26    }
27}
28