public class stringPalindrome {
    static boolean  reverse(int i,String S){
        if(i>=S.length()) return true;
        if(S.charAt(i) != S.charAt(S.length()-i-1)) return false;
        return reverse(i+1,S);
    }
    public static void main(String[] args) {
     stringPalindrome p =new stringPalindrome();
       String S = "ABBAc";
       System.out.println( reverse(0, S));
    }
}
