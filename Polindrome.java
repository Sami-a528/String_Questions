public class Polindrome {
    public static boolean PrintPolindrome(String str) {
        for(int i=0;i<str.length()/2;i++){
            int n = str.length();
            if(str.charAt(i) != str.charAt(n-1-i)){
                System.out.println("String is not a Polindrome");
                return false;
            }
        }
        System.out.println("String is a Polindrome");
        return true;
    }
    public static void main(String[] args) {
        String str = "racecar";
        System.out.println(PrintPolindrome(str));
    }
}
