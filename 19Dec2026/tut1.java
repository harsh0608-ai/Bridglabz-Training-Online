public class tut1 {
    public static void main(String[] args) {

        int[] units = {180, 220, 195, 310, 275, 200};

        int total = 0;
        int peak = units[0];
        int peakMonth = 1;
        int count = 0;

        for (int i = 0; i < units.length; i++) {
            total += units[i];

            if (units[i] > peak) {
                peak = units[i];
                peakMonth = i + 1;
            }
        }

        double average = (double) total / units.length;

        for (int i = 0; i < units.length; i++) {
            if (units[i] > average) {
                count++;
            }
        }

        System.out.println("6-Month Average :"+ average);
        System.out.println("Peak Month :" +peak);
        System.out.println("Above-Average Mos : " + count);
    }
}