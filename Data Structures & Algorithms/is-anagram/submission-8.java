class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sc = s.toCharArray();
        char[] tc = t.toCharArray();

        Arrays.sort(sc);
        Arrays.sort(tc);

        String sorted1 = new String(sc);
        String sorted2 = new String(tc);

        return sorted1.equals(sorted2);
    }
}
