package CrashDSA.SlidingWindow;

public class characterReplacement {
    public static int characterReplacementBrute(String s,int k){
        int n=s.length();
        int ans=0;
        for(int i=0;i<n;i++){
            int []freq=new int[26];
            for(int j=i;j<n;j++){
                char ch=s.charAt(j);
                freq[ch-'A']++;
                int maxFreq=0;
                for(int x=0;x<26;x++){
                    maxFreq=Math.max(maxFreq,freq[x]);
                }
                int windowLength=j-i+1;
                int replacement=windowLength-maxFreq;
                if(replacement<=k){
                    ans=Math.max(ans,windowLength);
                }
            }
        }
        return ans;
    }
    public static int characterReplacementOptimal(String s,int k){
        int []freq=new int[26];
        int left=0;
        int maxFreq=0;
        int ans=0;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            freq[ch-'A']++;
            maxFreq=Math.max(maxFreq,freq[ch-'A']);
            int windowLength=right-left+1;
            if(windowLength-maxFreq>k){
                char leftChar=s.charAt(left);
                freq[leftChar-'A']--;
                left++;
            }
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }

    static void main(String[] args) {
        String s = "AABABBA";
        int k = 1;

        int result = characterReplacementOptimal(s, k);

        System.out.println("Longest Repeating Character: " + result);
    }
}
