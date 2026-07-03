import java.util.Random;

public class RainfallMonitor {

    public static void main(String[] args) {

        // ---- for loop example: recording 30 days ----
        double[] rainForLoop = new double[30];
        for (int i = 0; i < 30; i++) {
            rainForLoop[i] = 0; // placeholder, real values filled below with random
        }

        // ---- while loop example doing the same thing ----
        double[] rainWhileLoop = new double[30];
        int day = 0;
        while (day < 30) {
            rainWhileLoop[day] = 0;
            day++;
        }
        // for loop is better here since we already know exactly how many days (30)
        // while loop is better when we don't know how many times we'll loop ahead of
        // time

        // ---- actual program: generate readings, compute stats ----
        Random rand = new Random();
        double[] readings = new double[30];
        double total = 0;
        int wetDays = 0;

        for (int i = 0; i < 30; i++) {
            readings[i] = rand.nextInt(61); // 0 to 60 mm
            total = total + readings[i];
            if (readings[i] > 30) {
                wetDays++;
            }
        }

        double average = total / 30;

        System.out.println("Total rainfall: " + total + " mm");
        System.out.println("Average rainfall: " + average + " mm");
        System.out.println("Wet days (>30mm): " + wetDays);

        // classify the month
        if (total <= 300) {
            System.out.println("Month classification: Dry");
        } else if (total < 600) {
            System.out.println("Month classification: Normal");
        } else {
            System.out.println("Month classification: Flood-risk");
        }
    }
}
