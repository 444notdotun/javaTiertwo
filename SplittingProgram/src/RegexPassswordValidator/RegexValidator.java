package RegexPassswordValidator;

public class RegexValidator {
    public static boolean isPhoneNumberValidator(String phoneNumber) {
        String pattern = "(080\\d{8})|(\\+235-*[0-9]{8})|(070)\\d{8}";
        return phoneNumber.matches(pattern);
    }

    public static boolean isEmailValidator(String email) {
        String pattern = "(\\w.*\\w[^_]\\d*@+\\w[^_].+\\w[^_])";
        return email.matches(pattern);
    }

}
