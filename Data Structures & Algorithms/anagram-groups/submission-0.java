class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {

            int[] count = new int[26];

            // Count character frequencies
            for (int j = 0; j < strs[i].length(); j++) {
                char ch = strs[i].charAt(j);
                count[ch - 'a']++;
            }

            // Convert frequency array into a key
            String key = "";

            for (int j = 0; j < 26; j++) {
                key = key + count[j] + "#";
            }

            // Check if key already exists
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<String>());
            }

            // Add original string to its group
            map.get(key).add(strs[i]);
        }

        return new ArrayList<>(map.values());
    }
}
