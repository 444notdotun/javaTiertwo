package passwordValidation;

public class PasswordValidation {

    public static String validatePassword(String password) {
        isBlank(password);
        return contain(password);
    };
    private static String contain(String password) {
        int count = 0;
        count += checkNumbers(password);
        count+=checkSpecialCharacter(password);
        count+=checkLength(password);
        if(count<1){
            throw new BlankPasswordException("invalid password");
        }
        return "Password is valid";
    }
    private static void isBlank(String password){
        if(password.isEmpty()){
            throw new BlankPasswordException("invalid password");
        }
    }
    private static int checkSpecialCharacter(String password){
        int checker = 0;
        String[] specialCharacters = {
                "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*",
                "+", ",", "-", ".", "/",
                ":", ";", "<", "=", ">", "?",
                "@",
                "[", "\\", "]", "^", "_",
                "`",
                "{", "|", "}", "~",
        };
        for( String specialCharacter : specialCharacters){
            if(password.contains(specialCharacter)){
                checker++;
            }
        }
        if(checker == 0){
            return 0;
        }

        return 1;
    }
    private static int checkNumbers(String password){
        int checker = 0;
        String [] numbers = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};
        for (String number : numbers){
            if(password.contains(number)){
                checker++;
            }
        }
        if(checker == 0){
            return  0;
        }
        return 1;
    }
    private static int checkLength(String password){
        if (password.length() < 8|password.length() > 20){
            return 0;
        }
        return 1;
    }
}
