
public class WaterBill {
    public static void main(String[] args) {

        double usage = 65;
        double charge;

        if (usage <= 20) {
            charge = usage * 15;
        } else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        } else {
            charge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        double rebate = 0;
        double levy = 0;

        if (usage < 15) {
            rebate = 100;
        }

        if (usage > 60) {
            levy = charge * 0.12;
        }

        double total = charge + levy - rebate;

        System.out.printf("Usage: %.0f kL | Usage Charge: Rs %.2f | Levy: Rs %.2f | Rebate: Rs %.2f | Total Bill: Rs %.2f",
                usage, charge, levy, rebate, total);
    }
}
