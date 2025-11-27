package closest_pairs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/**
 * acts as a user input
 */
public final class Shell {

    private static final String PROMT = "cp> ";

    private Shell() {
    }

    /**
     * runs the program
     *
     * @param args passes argsa
     * @throws IOException throws IOException
     */
    public static void main(String[] args) throws IOException {
        BufferedReader stdin
                = new BufferedReader(new InputStreamReader(System.in));
        execute(stdin);
    }

    /**
     * method that starts the gameloop, reads the users input and excecutes the
     * requested commands
     *
     * @param stdin passes the Buffered reader
     * @throws IOException throws IOException
     */
    private static void execute(BufferedReader stdin) throws IOException {
        List<Point> emptyList = new ArrayList<Point>();
        Field field = new Field(emptyList, emptyList);
        boolean quit = false;
        while (!quit) {
            System.out.print(PROMT);
            String input = stdin.readLine();
            if (input == null) {
                break;
            }
            emptyList = new ArrayList<Point>();

            String[] tokens = input.trim().split("\\s+");

            switch (input.charAt(0)) {
                case 'n' -> field = new Field(emptyList, emptyList);
                case 'a' -> cmdAdd(tokens, field);
                case 'r' -> cmdRemove(tokens, field);
                case 'p' -> cmdPrint(tokens, field);
                case 'q' -> quit = true;
                case 'h' -> cmdHelp();
                case 'd' -> cmdDistance(field);
                default -> error("not a valid command");
            }
        }
    }

    /**
     * help-method to edit the error messages printed by the individual methods
     *
     * @param message passes the message, that comes after the Error!
     */
    private static void error(String message) {
        System.out.println("Error! " + message);
    }

    /**
     * checks if the passed command has the right amount of arguments
     *
     * @param tokens    passes the arguments
     * @param arguments passes how many arguments there should be
     * @return true if right amount of arguments is passed, false if not
     */
    private static boolean isLongEnough(String[] tokens, int arguments) {
        if (tokens.length != arguments + 1) {
            error("Command " + tokens[0] + " needs " + arguments
                    + " arguments");
            return false;
        } else {
            return true;
        }
    }

    /**
     * checks if the passed String is an Integer
     *
     * @param argument passes the argument
     * @return true if argument is Integer
     */
    public static boolean isInteger(String argument) {
        try {
            Integer.parseInt(argument);
            return true;
        } catch (NumberFormatException e) {
            error("argument needs to be an Integer");
            return false;
        }
    }

    /**
     * checks if the passed String is only in lowercase letters
     *
     * @param argument passes the argument
     * @return true if argument is only in lowercase letters
     */
    public static boolean isInLowerCaseLetters(String argument) {
        boolean isInLowerCaseLetters = !argument.isEmpty();
        for (int i = 0; i < argument.length(); i++) {
            char itLetter = argument.charAt(i);
            if (!(itLetter - 97 < 27) || !(itLetter - 97 >= 0)) {
                error("argument needs to be in lower case letters");
                isInLowerCaseLetters = false;
            }
        }
        return isInLowerCaseLetters;
    }

    /**
     * excecutes the add command
     *
     * @param tokens passes the input String
     * @param field  passes the field to which the point is to be added
     */
    private static void cmdAdd(String[] tokens, Field field) {
        boolean isLongEnough = isLongEnough(tokens, 2);
        if (!isLongEnough) {
            return;
        }
        boolean isInteger = isInteger(tokens[2]) && isInteger(tokens[1]);

        if (isInteger) {
            int x = Integer.parseInt(tokens[1]);
            int y = Integer.parseInt(tokens[2]);
            boolean success = field.add(x, y);
            if (!success) {
                error(tokens[1] + " already exists");
            }
        }
    }

    /**
     * excecutes the remove command
     *
     * @param tokens passes the input String
     * @param field  passes the field from which the point is to be removed
     */
    private static void cmdRemove(String[] tokens, Field field) {
        boolean isLongEnough = isLongEnough(tokens, 2);
        if (!isLongEnough) {
            return;
        }
        boolean isInteger = isInteger(tokens[1]) && isInteger(tokens[2]);


        if (isInteger) {
            int x = Integer.parseInt(tokens[1]);
            int y = Integer.parseInt(tokens[2]);
            boolean success = field.remove(x, y);
            if (!success) {
                error(tokens[1] + " does not exist");
            }
        }
    }

    private static void cmdDistance(Field field) {
        if (!field.getList().isEmpty()) {
            IdentDistPairs minDistancePairs = field.getMinDistance();
            System.out.println(minDistancePairs.toString());
        } else {
            error("there are no points in the field");
        }
    }

    /**
     * excecutes the print command
     *
     * @param tokens passes the input String
     * @param field  passes the field to be printed
     */
    private static void cmdPrint(String[] tokens, Field field) {
        boolean isLongEnough = isLongEnough(tokens, 0);
        String result = field.toString();
        if (isLongEnough) {
            System.out.println(result);
        }
    }

    /**
     * prints the help text
     */
    private static void cmdHelp() {
        System.out.println("""
                ===============================
                WELCOME TO ClosestPoint
                ===============================
                COMMANDS:
                • new field:  creates a new field
                • add x y:    adds the point with coordinates (x, y)
                • remove x:   deletes the point with coordinates (x, y)
                • distance:   calculates the pairs with the lowest distance
                • print:      prints the elements of the field
                • quit:       terminates the program
                ===============================""");
    }
}

