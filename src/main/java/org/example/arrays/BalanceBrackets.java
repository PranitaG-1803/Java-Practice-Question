package org.example.arrays;

public class BalanceBrackets {
    public String isBalanced(String s) {

        while (true) {
            int orirginalLength = s.length();


            s = s.replace("[]", "");
            s = s.replace("()", "");
            s = s.replace("{}", "");

            int newLength = s.length();


            if (newLength == orirginalLength) {
                break;

            }


        }
        return s.length() == 0 ? "YES " : "NO";


    }

    public static void main(String[] args) {
        BalanceBrackets balanceBrackets = new BalanceBrackets();
        String s = "{[()]}";
        String s1 = "{{{{}]";
        System.out.println(balanceBrackets.isBalanced(s));
        System.out.println(balanceBrackets.isBalanced(s1));
    }
}
