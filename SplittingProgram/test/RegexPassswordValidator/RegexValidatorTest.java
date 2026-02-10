package RegexPassswordValidator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RegexValidatorTest {

    @Test
    public void test070Numbers() {
        String number = "07041048146";
        assertTrue(RegexValidator.isPhoneNumberValidator(number));
    }

    @Test
    public void test080Numbers() {
        String number = "08041048146";
        assertTrue(RegexValidator.isPhoneNumberValidator(number));
    }
    @Test
    public void testCountryNumbers() {
        String number = "+235-41048146";
        assertTrue(RegexValidator.isPhoneNumberValidator(number));
    }

    @Test
    public  void testEmailForSemicolon(){
        String email = "o.oladeji@semicolon.africa";
        assertTrue(RegexValidator.isEmailValidator(email));
    }
    @Test
    public  void testEmailForPersonal(){
        String email = "_____@abc.com";
        assertFalse(RegexValidator.isEmailValidator(email));
    }

    @Test
    public  void testEmailForEmail(){
        String email = "adedort_maha8n@gmail.com";
        assertTrue(RegexValidator.isEmailValidator(email));
    }

}