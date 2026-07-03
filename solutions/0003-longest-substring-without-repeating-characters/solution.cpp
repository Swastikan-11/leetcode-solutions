class Solution {
public:
    int lengthOfLongestSubstring(string s) {
        vector<int> last(256, -1); // ASCII last seen index
        int l = 0;
        int best = 0;

        for (int r = 0; r < (int)s.size(); r++) {
            unsigned char c = s[r];

            // If character was seen inside current window, move left pointer
            if (last[c] >= l) {
                l = last[c] + 1;
            }

            last[c] = r;
            best = max(best, r - l + 1);
        }

        return best;
    }
};
