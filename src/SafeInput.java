import java.util.Scanner;
public class SafeInput {
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retVal;
        do {
            System.out.print(prompt + ": ");
            retVal = pipe.nextLine().trim();
            if (retVal.length() == 0) {
                System.out.println("Input must not be empty. Please try again.");
            }
        } while (retVal.length() == 0);
        return retVal;
    }
    public static int getInt(Scanner pipe, String prompt) {
        int retVal;
        while (true) {
            System.out.print(prompt + ": ");
            String line = pipe.nextLine().trim();
            try {
                retVal = Integer.parseInt(line);
                return retVal;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retVal;
        while (true) {
            retVal = getInt(pipe, prompt + " [" + low + "-" + high + "]");
            if (retVal < low || retVal > high) {
                System.out.println("Input out of range. Please enter between " + low + " and " + high + ".");
            } else {
                return retVal;
            }
        }
    }


    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String retVal;
        while (true) {
            System.out.print(prompt + ": ");
            retVal = pipe.nextLine().trim();
            if (retVal.matches(regEx)) {
                return retVal;
            }
            System.out.println("Input does not match required format. Please try again.");
        }
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        while (true) {
            System.out.print(prompt + " [Y/N]: ");
            String resp = pipe.nextLine().trim().toUpperCase();
            if (resp.equals("Y") || resp.equals("YES")) return true;
            if (resp.equals("N") || resp.equals("NO")) return false;
            System.out.println("Please enter Y or N.");
        }
    }
}
