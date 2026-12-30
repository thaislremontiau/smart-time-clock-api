package api.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ABNValidator
        implements ConstraintValidator<ValidABN, String> {

    private static final int[] WEIGHTS = {
            10, 1, 3, 5, 7, 9, 11, 13, 15, 17, 19
    };

    @Override
    public boolean isValid(
            String abn,
            ConstraintValidatorContext context) {

        if (abn == null || abn.isBlank()) {
            return true;
        }

        if (!abn.matches("[0-9]{11}")) {
            return false;
        }

        int sum = 0;

        for (int i = 0; i < WEIGHTS.length; i++) {

            int digit = abn.charAt(i) - '0';

            if (i == 0) {
                digit -= 1;
            }

            sum += digit * WEIGHTS[i];
        }

        return sum % 89 == 0;
    }
}