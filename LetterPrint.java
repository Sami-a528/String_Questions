public class LetterPrint {
    public static void PrintLetter(String str) {
        for(int i=0;i<str.length();i++){
            System.out.print(str.charAt(i)+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        String firstname = "Samiullah";
        String lastname = "Alam";
        String fullname = firstname+" " +lastname;
        PrintLetter(fullname);
    }
}// Print the letter of a Word.
