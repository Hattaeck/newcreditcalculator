public class NewCreditPaymentService {

    public double calculate(double creditSum, int creditPeriodYears, double interestRate ) {

        int creditPeriodMonths = creditPeriodYears * 12;
        double monthlyRate = interestRate / 100 / 12;
        double power = Math.pow(1 + monthlyRate, creditPeriodMonths);
        double monthPay = creditSum * (monthlyRate * power) / (power - 1);


        return monthPay;



    }
}
