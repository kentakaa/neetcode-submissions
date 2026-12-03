class Solution {
    public boolean isAnagram(String s, String t) {
if(s.length() != t.length()){
    return false;

}
char[] sSrt = s.toCharArray();
char[] tSrt = t.toCharArray();
Arrays.sort(sSrt);
Arrays.sort(tSrt);
return Arrays.equals(sSrt, tSrt);
    }
}
