class Solution {
    public String replaceDigits(String s) {
        char ans[]=s.toCharArray();
        for(int i =1;i<s.length();i+=2){
            int a= ans[i]-'0';
            ans[i] = (char)(ans[i-1]+a);

        }
        return new String(ans);
    }
}