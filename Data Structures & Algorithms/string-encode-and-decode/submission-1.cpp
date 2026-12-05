class Solution {
public:
    string encode(vector<string>& strs) {
        string res;
        for (auto &el : strs) {
            res += to_string(el.size()) + "#" + el;
        }
        return res;
    }

    vector<string> decode(string s) {
        vector<string> ans;
        int i = 0;
        while (i < s.size()) {
            // find length
            int j = i;
            while (s[j] != '#') {
                j++;
            }
            int len = stoi(s.substr(i, j - i));
            // move past '#'
            j++;
            // take the string of length 'len'
            ans.push_back(s.substr(j, len));
            // move i to next encoded part
            i = j + len;
        }
        return ans;
    }
};
