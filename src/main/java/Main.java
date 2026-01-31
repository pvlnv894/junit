import taxes.*;
import deals.*;

public class Main {
    public static void main(String[] args) {
        Company c1 = new Company("Компания A", new taxes.TaxDebit());
        Company c2 = new Company("Компания B", new taxes.TaxDebitMinusCredit());

        c1.shiftMoney(100000);
        c2.shiftMoney(82000);
        c1.shiftMoney(-2300);
        c1.shiftMoney(-2000);
        c2.shiftMoney(-30000);

        c1.payTaxes();
        c2.payTaxes();

        c1.setTaxSystem(new taxes.TaxDebitMinusCredit());
        c1.shiftMoney(800);
        c1.payTaxes();

        Deal[] deals = {new Sale("картошка", 82000), new Expenditure("морковка", 60000)};

        System.out.println(c1.applyDeals(deals));
    }
}