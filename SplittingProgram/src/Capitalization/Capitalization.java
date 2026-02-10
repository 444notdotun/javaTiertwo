package Capitalization;

public class Capitalization {

    public static String  capitalize(String words){
        return  capitalizeFirstIndex(splitWords(words));
    }


    private static String capitalizeFirstIndex(String[] words){
        StringBuilder result = new StringBuilder();
        for(String word : words){
            for (int i = 0; i < word.length(); i++){
                if(i==0){
                    result.append(String.valueOf(word.charAt(i)).toUpperCase());
                }
                else{
                    result.append((word.charAt(i)));
                }
            }
            result.append(" ");
        }
        return result.toString();
    }
    private static String[] splitWords(String word){
        return word.split(" ");
    }
}
