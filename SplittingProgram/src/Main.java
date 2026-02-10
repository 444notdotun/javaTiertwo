import Capitalization.Capitalization;
import DecorativePattern.*;
import RegexPassswordValidator.RegexValidator;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    static void main() throws IOException {
//        String[] names = {
//                "Nnaji Moses",
//                "Ijioma Nissi",
//                "Nelson Ebenezer",
//                "Jesutoba",
//                "Ejika Collins",
//                "Faith Olarinwaju",
//                "Kareem Haliyah",
//                "Olatunbosun Martins",
//                "Michael Philip",
//                "Olatunji Emmanuel",
//                "Stanly Okafor",
//                "Faithia Oyinloye",
//                "Oyinade Adedokun",
//                "Umoh Joseph",
//                "Noubata Benny",
//                "Ekwe Emmanuel",
//                "Adamson",
//                "Adewole Adedotun",
//        };
//        IO.println(output(getResult(names)));
//
//        Beverages coffee = new Coffee(10);
//
//        coffee = new Sugar(coffee);
//        coffee = new Milk(coffee);
//        coffee = new Sand(coffee);
//
//        IO.println(coffee.getCost());
//
//        String password  ="";
//
//        try{
//            IO.println(PasswordValidation.validatePassword(password));
//        } catch (PasswordValidationException _) {
//            IO.println("Invalid password");
//
//        }
        String number = "07041048146";
        IO.println(RegexValidator.isPhoneNumberValidator(number));

        String words = "this is a test";
        IO.println(Capitalization.capitalize(words));
        /***
         * 1.create a path that points to a  location on the computer
         * 2. use a method of class file to operate the file
         *
         */

        String fileLocation ="/home/notdotun/Desktop/GITHUB/javaTiertwo/SplittingProgram/src/example";
        String fileName = "test.json";
        Path locationPath = Path.of(fileLocation, fileName);
        IO.println(locationPath.getFileSystem());
        Files.createFile(locationPath);

        String fileLocation2 ="/home/notdotun/Desktop/GITHUB/javaTiertwo/SplittingProgram/src/example";
        String fileNameYaml = "test.yaml";
       Path locationPathYaml = Path.of(fileLocation2, fileNameYaml);
        IO.println(locationPath.getFileSystem());
        Files.createFile(locationPathYaml);


    }


    public static String[][] getResult(String[] names){
        SecureRandom random = new java.security.SecureRandom();
        String[][] result = new String[6][3];
        List<String> nameList = new ArrayList<>(Arrays.asList(names));
        for(int i = 0; i < 6; i++){
            for(int j = 0; j < 3; j++){
                java.util.Collections.shuffle(nameList, random);
                int idx = random.nextInt(nameList.size());
                result[i][j] = nameList.remove(idx);
            }
        }
        return result;
    }
    public static String output(String[][] result){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < result.length; i++){
            sb.append("Group ").append(i+1).append(": ");
            for(int j = 0; j < result[i].length; j++){
                sb.append(result[i][j]);
                if(j < result[i].length - 1) sb.append(", ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}


