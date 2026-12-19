class Solution {
    // s가 words로 시작하는 접두사 문자열인지 판단
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(w);
            if (sb.length()==s.length()) {
                return sb.toString().equals(s);
            } else if (sb.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}