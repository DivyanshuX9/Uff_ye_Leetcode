class Solution {
    public String replaceDigits(String s) {
        StringBuilder str=new StringBuilder();
        for(char m:s.toCharArray()){
            if(m>=97 && m<=122){
                str.append(m);
            }else{
                str.append((char)(str.charAt(str.length()-1)+m-'0'));
            }
        }
        return str.toString();
    }
}