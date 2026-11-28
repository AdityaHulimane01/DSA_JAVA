public class stringBuilder {
    public static void main(String[] args) {
        StringBuilder s1 = new StringBuilder("");

        for (char ch = 'A'; ch < 'Z'; ch++) {
            s1.append(ch);
        }
        System.out.println(s1);
    }
}
