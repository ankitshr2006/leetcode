
class Solution {
    public int numberOfSubstrings(String s) {
        int l = 0;
        int count = 0;

        Map<Character, Integer> map = new HashMap<>();

        for (int r = 0; r < s.length(); r++) {

            char ch = s.charAt(r);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.size() == 3) {

                count += s.length() - r;

                char leftChar = s.charAt(l);

                map.put(leftChar, map.get(leftChar) - 1);

                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }

                l++;
            }
        }

        return count;
    }
}
