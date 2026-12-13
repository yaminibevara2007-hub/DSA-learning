class Solution {
    public String replaceDigits(String s) {
        char ans[]=s.toCharArray();
        for(int i =0;i<s.length()-1;i+=2){
            int a = ans[i+1]-'0';
            ans[i+1] = (char)(ans[i]+a);

        }
        return new String(ans);
    }
}