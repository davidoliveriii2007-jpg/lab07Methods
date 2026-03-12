public class Lab07 {
    public static int twoNumbers(int a, int b, int c) {
        int sum = a + b;
        int result = sum * c;
        return result;
    }
    public static void main(String[] args) {
        int answer1 = twoNumbers(8, 4, 5);
        System.out.println("twoNumbers(8, 4, 5) = " + answer1);
        int answer2 = twoNumbers(10, 2, 5);
        System.out.println("twoNumbers(10, 2, 5) = " + answer2);
        int answer3 = twoNumbers(2, 3, 12);
        System.out.println("twoNumbers(2, 3, 12) = " + answer3);
    }
}