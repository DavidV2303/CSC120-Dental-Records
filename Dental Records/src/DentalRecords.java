import java.util.Scanner;


/**
 * Records and manages dental information for a Florida family.
 * Allows users to print dental records, extract teeth, and
 * calculate root canal indices.
 *
 * @author David Vega
 */

public class DentalRecords {

    private static final Scanner keyboard = new Scanner(System.in);
    private static final int MAX_FAMILY_SIZE = 6;
    private static final int NUMBER_OF_TOOTH_LAYERS = 2;
    private static final int MAX_TEETH_PER_LAYER = 8;

    /**
     * Starts the Dental Records program by initializing the
     * necessary arrays, collecting family information, and
     * displaying the interactive menu.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        int familySize;
        String[] familyNames = new String[MAX_FAMILY_SIZE];
        char[][][] teeth = new char[MAX_FAMILY_SIZE][NUMBER_OF_TOOTH_LAYERS][MAX_TEETH_PER_LAYER];
        int[][] toothCounts = new int[MAX_FAMILY_SIZE][NUMBER_OF_TOOTH_LAYERS];

        System.out.println("Welcome to the Floridian Tooth Records");
        System.out.println("--------------------------------------");

        familySize = getFamilySize();

        getFamilyData(familySize, familyNames, teeth, toothCounts);

        runMenu(familySize, familyNames, teeth, toothCounts);

    }

    /**
     * Prompts the user to enter the number of family members.
     * Repeatedly requests input until the number is between
     * 1 and MAX_FAMILY_SIZE, inclusive.
     *
     * @return the validated number of family members
     */
    public static int getFamilySize() {
        int familySize;


        System.out.printf("%-44s : ", "Please enter number of people in the family");

        familySize = keyboard.nextInt();

        while (familySize > MAX_FAMILY_SIZE || familySize <= 0) {
            System.out.printf("%-44s : ", "Invalid number of people, try again");
            familySize = keyboard.nextInt();
        }
        return familySize;
    }


    /**
     * Collects and stores the names and dental records of each
     * family member. Validates tooth input to ensure that only
     * I, B, or M characters are entered and that each tooth
     * layer contains no more than MAX_TEETH_PER_LAYER teeth.
     * Stores the tooth types and their recorded counts in
     * the corresponding arrays.
     *
     * @param familySize  the number of family members
     * @param familyNames the array storing family member names
     * @param teeth       the three-dimensional array storing tooth types
     * @param toothCounts the array storing the number of recorded
     *                    teeth for each family member and layer
     */
    public static void getFamilyData(int familySize, String[] familyNames, char[][][] teeth, int[][] toothCounts) {
        int nameIndex;
        int layer;
        String memberName;
        String layerName;
        String teethInput;
        int teethIndex;
        char currentTooth;
        boolean validTeeth;

        // Consume the newline remaining after reading the family size
        keyboard.nextLine();

        for (nameIndex = 0; nameIndex < familySize; nameIndex++) {
            System.out.printf("%-44s : ", "Please enter the name for family member " + (nameIndex + 1));
            memberName = keyboard.nextLine();
            familyNames[nameIndex] = memberName;

            for (layer = 0; layer < NUMBER_OF_TOOTH_LAYERS; layer++) {

                if (layer == 0) {
                    layerName = "uppers";
                } else {
                    layerName = "lowers";
                }
                System.out.printf("%-44s : ", "Please enter the " + layerName + " for " + memberName);

                do {
                    validTeeth = true;

                    teethInput = keyboard.nextLine();
                    teethInput = teethInput.toUpperCase();


                    //Validate each tooth character before storing the record
                    for (teethIndex = 0; teethIndex < teethInput.length(); teethIndex++) {

                        currentTooth = teethInput.charAt(teethIndex);

                        if (currentTooth != 'I' && currentTooth != 'B' && currentTooth != 'M') {
                            validTeeth = false;
                        }

                    }

                    if (!validTeeth) {
                        System.out.printf("%-44s : ", "Invalid teeth types, try again");
                    } else if (teethInput.length() > MAX_TEETH_PER_LAYER) {
                        System.out.printf("%-44s : ", "Too many teeth, try again");
                        validTeeth = false;
                    }

                } while (!validTeeth);

                toothCounts[nameIndex][layer] = teethInput.length();

                for (teethIndex = 0; teethIndex < teethInput.length(); teethIndex++) {
                    teeth[nameIndex][layer][teethIndex] = teethInput.charAt(teethIndex);
                }

            }
        }

    }


    /**
     * Displays and processes the interactive menu for the
     * Dental Records program. Allows the user to print dental
     * records, extract a tooth, calculate root canal indices,
     * or exit the program. Validates menu selections and
     * repeats until the user chooses to exit.
     *
     * @param familySize  the number of family members
     * @param familyNames the array containing family member names
     * @param teeth       the three-dimensional array containing tooth types
     * @param toothCounts the array containing the number of recorded
     *                    teeth for each family member and layer
     */
    public static void runMenu(int familySize, String[] familyNames, char[][][] teeth, int[][] toothCounts) {
        System.out.println();
        String menuOption;
        boolean validOption;

        do {
            System.out.printf("%-44s : ", "(P)rint, (E)xtract, (R)oot, e(X)it");

            do {
                validOption = true;
                menuOption = keyboard.nextLine().toUpperCase();

                if (!menuOption.equals("P") && !menuOption.equals("E") && !menuOption.equals("R") && !menuOption.equals("X")) {
                    System.out.printf("%-44s : ", "Invalid menu option, try again");
                    validOption = false;
                }

            } while (!validOption);

            switch (menuOption) {
                case "P":
                    printTeeth(familySize, familyNames, teeth, toothCounts);
                    System.out.println();
                    break;
                case "E":
                    extractTooth(familySize, familyNames, teeth, toothCounts);
                    System.out.println();
                    break;
                case "R":
                    calculateRoots(familySize, teeth, toothCounts);
                    System.out.println();
                    break;
                case "X":
                    System.out.println();
                    System.out.println("Exiting the Floridian Tooth Records :-)");
                    break;

            }
        } while (!menuOption.equals("X"));

    }


    /**
     * Displays the dental records of all family members.
     * Prints each family member's name followed by their
     * upper and lower teeth, showing each tooth's position
     * number and corresponding type.
     *
     * @param familySize  the number of family members
     * @param familyNames the array containing family member names
     * @param teeth       the three-dimensional array containing tooth types
     * @param toothCounts the array containing the number of recorded
     *                    teeth for each family member and layer
     */
    public static void printTeeth(int familySize, String[] familyNames, char[][][] teeth, int[][] toothCounts) {
        int nameIndex;
        int layer;
        int teethIndex;
        String toothLayer;

        System.out.println();

        for (nameIndex = 0; nameIndex < familySize; nameIndex++) {
            System.out.println(familyNames[nameIndex]);

            for (layer = 0; layer < toothCounts[nameIndex].length; layer++) {
                if (layer == 0) {
                    toothLayer = "Uppers:";
                } else {
                    toothLayer = "Lowers:";
                }

                System.out.printf("  %-9s", toothLayer);

                for (teethIndex = 0; teethIndex < toothCounts[nameIndex][layer]; teethIndex++) {
                    System.out.printf("%d:%c  ", teethIndex + 1, teeth[nameIndex][layer][teethIndex]);

                }

                System.out.println();

            }
        }

    }


    /**
     * Allows the user to extract a tooth from a family member's
     * dental records. Validates the family member's name,
     * selected tooth layer, and tooth number. Checks whether
     * an extractable tooth is available and changes the
     * selected tooth's type to M to indicate a missing tooth.
     * Returns without extracting if no teeth are available.
     *
     * @param familySize  the number of family members
     * @param familyNames the array containing family member names
     * @param teeth       the three-dimensional array containing tooth types
     * @param toothCounts the array containing the number of recorded
     *                    teeth for each family member and layer
     */
    public static void extractTooth(int familySize, String[] familyNames, char[][][] teeth, int[][] toothCounts) {
        String selectedName;
        int memberIndex;
        boolean memberFound;
        String selectedLayer;
        int layer;
        boolean validLayer;
        int toothNumber;
        boolean validTooth;
        boolean hasExtractableTooth;
        int teethIndex;

        System.out.printf("%-44s : ", "Which family member");

        do {

            memberFound = false;

            selectedName = keyboard.nextLine();

            for (memberIndex = 0; memberIndex < familySize; memberIndex++) {

                if (selectedName.equalsIgnoreCase(familyNames[memberIndex])) {

                    memberFound = true;
                    break;
                }
            }

            if (!memberFound) {
                System.out.printf("%-44s : ", "Invalid family member, try again");
            }

        } while (!memberFound);

        System.out.printf("%-44s : ", "Which tooth layer (U)pper or (L)ower");

        do {

            validLayer = false;
            selectedLayer = keyboard.nextLine();

            selectedLayer = selectedLayer.toUpperCase();

            if (selectedLayer.equals("U") || selectedLayer.equals("L")) {
                validLayer = true;

            } else {
                System.out.printf("%-44s : ", "Invalid layer, try again");
            }

        } while (!validLayer);

        if (selectedLayer.equals("U")) {
            layer = 0;
        } else {
            layer = 1;
        }


        // Check that at least one tooth remains available for extraction
        hasExtractableTooth = false;
        for (teethIndex = 0; teethIndex < toothCounts[memberIndex][layer]; teethIndex++) {

            if (teeth[memberIndex][layer][teethIndex] != 'M') {
                hasExtractableTooth = true;
                break;
            }
        }

        if (!hasExtractableTooth) {
            System.out.println();
            System.out.println("All teeth are missing");
            return;
        }

        System.out.printf("%-44s : ", "Which tooth number ");

        do {
            validTooth = false;

            toothNumber = keyboard.nextInt();

            if (toothNumber <= toothCounts[memberIndex][layer] && toothNumber >= 1) {
                if (teeth[memberIndex][layer][toothNumber - 1] == 'M') {
                    System.out.printf("%-44s : ", "Missing tooth, try again");
                } else {
                    validTooth = true;

                }
            } else {
                System.out.printf("%-44s : ", "Invalid tooth number, try again");
            }

        } while (!validTooth);

        keyboard.nextLine();

        // Convert the one-based tooth number to a zero-based array index
        teeth[memberIndex][layer][toothNumber - 1] = 'M';


    }


    /**
     * Calculates and displays the root canal indices for the
     * family. Counts all incisors (I), bicuspids (B), and
     * missing teeth (M) across the dental records and uses
     * these counts to solve the equation Ix^2 + Bx - M = 0.
     * Handles quadratic and linear equations, as well as
     * cases with infinitely many solutions or no solutions.
     * Displays numerical roots to two decimal places.
     *
     * @param familySize  the number of family members
     * @param teeth       the three-dimensional array containing tooth types
     * @param toothCounts the array containing the number of recorded
     *                    teeth for each family member and layer
     */
    public static void calculateRoots(int familySize, char[][][] teeth, int[][] toothCounts) {

        int iCount = 0;
        int bCount = 0;
        int mCount = 0;

        int nameIndex;
        int layer;
        int teethIndex;

        double discriminant;
        double root1;
        double root2;

        for (nameIndex = 0; nameIndex < familySize; nameIndex++) {
            for (layer = 0; layer < toothCounts[nameIndex].length; layer++) {
                for (teethIndex = 0; teethIndex < toothCounts[nameIndex][layer]; teethIndex++) {

                    if (teeth[nameIndex][layer][teethIndex] == 'I') {
                        iCount++;
                    } else if (teeth[nameIndex][layer][teethIndex] == 'B') {
                        bCount++;
                    } else if (teeth[nameIndex][layer][teethIndex] == 'M') {
                        mCount++;
                    }

                }
            }
        }


        // Solve the quadratic equation or handle its special case
        if (iCount > 0) {
            discriminant = Math.pow(bCount, 2) + (4 * iCount * mCount);
            root1 = (-bCount + Math.sqrt(discriminant)) / (2 * iCount);
            root2 = (-bCount - Math.sqrt(discriminant)) / (2 * iCount);
            System.out.printf("%-23s%.2f%n", "One root canal at", root1);
            System.out.printf("%-23s%.2f%n", "Another root canal at", root2);
        } else if (bCount > 0) {
            root1 = (double) mCount / bCount;
            System.out.printf("One root canal at   %.2f%n", root1);
        } else if (mCount == 0) {
            System.out.println("Infinitely many solutions");
        } else {
            System.out.println("No Solutions");
        }


    }


}