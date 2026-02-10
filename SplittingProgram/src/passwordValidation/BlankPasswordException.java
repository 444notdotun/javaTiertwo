package passwordValidation;

public class BlankPasswordException extends PasswordValidationException {
    public BlankPasswordException(String message) {
        super(message);
    }
}
