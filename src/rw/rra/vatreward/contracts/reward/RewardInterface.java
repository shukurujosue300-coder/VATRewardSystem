package rw.rra.vatreward.contracts.reward;

public interface RewardInterface {

    public default void rewardUser(String userId, double amount){

    };

    public abstract void displayConsumer(String userId);


}
