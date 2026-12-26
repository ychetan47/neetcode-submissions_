class Solution {
    public String longestCommonPrefix(String[] strs) {

        if (strs.length == 1) {
            return strs[0];
        }


        int min_len = Integer.MAX_VALUE;

        for (String s : strs) {
            min_len = Math.min(min_len, s.length());
        }

        String result = "";


        for (int i = 0; i < min_len; i++) {

            char c = strs[0].toCharArray()[i];
            boolean isBreak = false;

            for (int i1 = 0; i1 < strs.length; i1++) {
                if (c != strs[i1].toCharArray()[i]) {
                    isBreak = true;
                    break;
                }
            }
            if (!isBreak) {
                result = result + c;
            }else{
                break;
            }

        }

        return result;
    }
}