class Solution {
    public int numberOfSubstrings(String s) {

        int l = 0;
        int count = 0;

        int[] arr = new int[3];

        for (int r = 0; r < s.length(); r++) {

            char ch = s.charAt(r);
            int index = ch - 'a';

            arr[index]++;

            while (arr[0] > 0 && arr[1] > 0 && arr[2] > 0) {

                count += s.length() - r;

                char leftChar = s.charAt(l);
                arr[leftChar - 'a']--;

                l++;
            }
        }

        return count;
    }
}
