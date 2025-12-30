public class Substring {
    public static String PrintSubstring(String str,int si,int ei) {
        String substr = "";
        for(int i=si;i<ei;i++){
            substr += str.charAt(i);
        }
        return substr;
    }
    public static void main(String[] args) {
        String str = "HelloWorld";
        //System.out.println(str.substring(0,5));  This is the inbuilt function in java.
        System.out.println(PrintSubstring(str, 0, 5));
    }
}
