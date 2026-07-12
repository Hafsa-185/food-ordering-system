package org.example;
import java.util.Scanner;

public class InstallmentByValuePayment implements PaymentMethod{
    private int months;
    private double installmentValue;
    Scanner input=new Scanner(System.in);



    public int getMonths() {
        return months;
    }

    public void setMonths(int months) {
        this.months = months;
    }

    public double getInstallmentValue() {
        return installmentValue;
    }

    public void setInstallmentValue(double installmentValue) {
        this.installmentValue = installmentValue;
    }


    @Override
    public void collectInfo() {
        System.out.println("Enter number of months: ");
        int months=input.nextInt();
        setMonths(months);

        System.out.println("Enter value of installment: ");
        double installmentValue=input.nextDouble();
        setInstallmentValue(installmentValue);
    }

    @Override
    public void getRiciept() {
        System.out.println(getMonths() + "    "  + getInstallmentValue());
    }
}
