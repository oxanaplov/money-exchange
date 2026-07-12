import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
   start();
    }
    static void start(){
        System.out.println("Введите вашу сумму:");
        Scanner scanner = new Scanner(System.in);
        int valueSum = scanner.nextInt();
        System.out.println("Выберите нужную валюту:");
        System.out.println("1. USD");
        System.out.println("2. EURO");
        int choice = scanner.nextByte();
        String result = converSum(valueSum, choice);
        int dot = result.indexOf(".");
        String finalRes = result.substring(0,dot+2);
        System.out.println("Сумма по текущему курсу: " + finalRes);
        start();


    }
    static String converSum(int valueSum, int choice){
        double rubToDollar = 0.013;
        double rubToEuro = 0.011;
        switch (choice){
            case 1:
                double usdResult = valueSum * rubToDollar;
                String usdStr = String.valueOf(usdResult);
                return usdStr;
            case 2:
                double euroResult = valueSum * rubToEuro;
                String euroStr = String.valueOf(euroResult);
                return euroStr;
        }
        return "0";
    }
}
