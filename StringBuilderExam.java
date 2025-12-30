public class StringBuilderExam {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("");
        for(char ch='a';ch<='z';ch++){
            sb.append(ch+" ");
        }
        System.out.println(sb);
        System.out.println(sb.length());//lenthcount with space value also so 52 isthelengh.
    }
}
