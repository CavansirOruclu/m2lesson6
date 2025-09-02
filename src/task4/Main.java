package task4;


public class Main {
    public static void main(String[] args) {
        Calculator<Integer> intCalc = new Calculator<>();
        System.out.println("Square of 5 : "  + intCalc.square(5));
        System.out.println("Sum of 5 and 7 : " + intCalc.sum(5, 7));

        Calculator<Double> doubleCalc = new Calculator<>();
        System.out.println("Square of 5.5 : " + doubleCalc.square(5.5));
        System.out.println("Sum of 5.5 and 4.5 : " + doubleCalc.sum(5.5, 4.5));
    }
}
