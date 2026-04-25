package util;


public class CalculationUtil {

    public static double dailyRequired(double target, double current, int daysLeft) {
        if (daysLeft <= 0) return 0;
        return (target - current) / daysLeft;
    }
}