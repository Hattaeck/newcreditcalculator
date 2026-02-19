public class Main {
    public static void main(String[] args) {
        NewCreditPaymentService service = new NewCreditPaymentService();



        int creditSum = 1000000;
        int creditPeriodYears1 = 1;
        int creditPeriodYears2 = 2;
        int creditPeriodYears3 = 3;

        double interestRate = 9.99;


        double monthPay1 = service.calculate(creditSum, creditPeriodYears1, interestRate);
        System.out.println((int) monthPay1);


        double monthPay2 = service.calculate(creditSum, creditPeriodYears2, interestRate);
        System.out.println((int) monthPay2);


        double monthPay3 = service.calculate(creditSum, creditPeriodYears3, interestRate);
        System.out.println((int) monthPay3);


    }
}