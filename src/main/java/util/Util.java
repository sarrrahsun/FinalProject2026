package util;

public class Util {

    /**
     * converts a given string to titlecase
     * @param str the given string
     * @return the given string in titlecase
     */
    public static String toTitleCase(String str) {
        String[] words = str.toLowerCase().split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                result += words[i].substring(0,1).toUpperCase() + words[i].substring(1) + " ";
            }
        }

        return result.trim();
    }
}
