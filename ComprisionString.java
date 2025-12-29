public class ComprisionString {
    public static void main(String[] args) {
        String s1 = "Sami";
        String s2 = "Sami";
        String s3 = new String("Sami");  // it takes string as new String.
        if (s1==s2) { // it takes both string as a older string.
            System.out.println("String is Equal");
        }else{
            System.out.println("String is not Equal");
        }

        if (s1==s3) {
            System.out.println("String is Equal");
        }else{
            System.out.println("String is not Equal");
        }

        if (s1.equals(s3)) {
            System.out.println("String is Equal");
        }else{
            System.out.println("String is not Equal");
        }
    }
}
// Comprision of String.