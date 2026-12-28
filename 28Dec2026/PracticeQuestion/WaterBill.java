public class WaterBill {
    public static void main(String[] args) {

        int usage = 65;
        double charge = 0;
        double rebate = 0;
        double levy = 0;

        if (usage <= 20) {
            charge = usage * 15;
        } else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        } else {
            charge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        if (usage < 15) {
            rebate = 100;
        } else if (usage > 60) {
            levy = charge * 0.12;
        }

        double total = charge - rebate + levy;

        System.out.println("Usage Charge :"+charge+" levy :"+levy+" total cost :"+total);
    }
}