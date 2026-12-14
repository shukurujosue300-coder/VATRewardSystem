package rw.rra.vatreward.service.reward.calculation;

public class RewardCalculator {

    public double calculateVat(double amount, double vatRate) {
        return amount * vatRate;
    }
    public static double calculateReward(double amount, double rewardRate) {
        return amount * rewardRate;
    }
}
