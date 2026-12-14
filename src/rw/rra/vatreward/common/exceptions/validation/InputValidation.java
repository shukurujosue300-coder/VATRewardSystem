package rw.rra.vatreward.common.exceptions.validation;

public class InputValidation {
    public static boolean isValidAmount(double amount) {
        return amount >= 0;
    }
}
