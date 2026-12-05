package CrashDSA.SlidingWindow;

public class minWindow {
    public static String minWindow(String s,String t) {
        int minLength = Integer.MIN_VALUE;
        String ans = "";
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                String sub = s.substring(i, j + 1);
                if (containsAll(sub, t)) {
                    if (sub.length() < minLength) {
                        minLength = sub.length();
                        ans = sub;
                    }
                }
            }
        }
        return ans;
    }
    public static boolean containsAll(String sub,String t){
        int []freq=new int[128];
        for(char ch:sub.toCharArray()){
            freq[ch]++;
        }
        for(char ch:t.toCharArray()){
            freq[ch]--;
            if(freq[ch]<0){
                return false;
            }
        }
        return true;
    }



    public static String minWindowOptimal(String s, String t) {

            if (s.length() < t.length()) {
                return "";
            }

            int[] need = new int[128];

            // Step 1: Store frequency of t
            for (char ch : t.toCharArray()) {
                need[ch]++;
            }

            int left = 0;
            int required = t.length();

            int minLength = Integer.MAX_VALUE;
            int start = 0;

            // Step 2: Expand window
            for (int right = 0; right < s.length(); right++) {

                char ch = s.charAt(right);

                if (need[ch] > 0) {
                    required--;
                }

                need[ch]--;

                // Step 3: Shrink window
                while (required == 0) {

                    int windowLength = right - left + 1;

                    // Update minimum window
                    if (windowLength < minLength) {

                        minLength = windowLength;
                        start = left;
                    }

                    char leftChar = s.charAt(left);

                    need[leftChar]++;

                    if (need[leftChar] > 0) {
                        required++;
                    }

                    left++;
                }
            }

            // Step 4: Return answer
            if (minLength == Integer.MAX_VALUE) {
                return "";
            }

            return s.substring(start, start + minLength);
        }

        public static void main(String[] args) {

            String s = "ADOBECODEBANC";
            String t = "ABC";

            System.out.println(minWindow(s, t));
        }
    }

