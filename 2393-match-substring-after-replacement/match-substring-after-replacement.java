class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n = sub.length();

        Map<Character, Set<Character>> mp = new HashMap<>();
        for (char[] mapping : mappings) {
            char from = mapping[0];
            char to = mapping[1];

            if (!mp.containsKey(from)) {
                mp.put(from, new HashSet<>());
            }

            mp.get(from).add(to);
        }

        for (int i = 0; i <= m - n; i++) {
            boolean found = true;

            for (int j = 0; j < n; j++) {
                char c1 = sub.charAt(j);
                char c2 = s.charAt(i + j);

                if (c1 != c2 &&  (!mp.containsKey(c1) || !mp.get(c1).contains(c2))) {
                    found = false;
                    break;
                }
            }

            if (found)
                return true;
        }

        return false;
    }
}