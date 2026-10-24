import java.util.Scanner;

/**
 * Records and manages dental information for a Florida family.
 * Allows users to print records, extract teeth, and calculate
 * root canal indices from the family's tooth types.
 *
 * @author David Vega
 */
public class DentalRecords {

    private static final Scanner keyboard = new Scanner(System.in);
    private static final int MAX_FAMILY_SIZE = 6;
    private static final int NUMBER_OF_TOOTH_LAYERS = 2;
    private static final int MAX_TEETH_PER_LAYER = 8;
    private static final int INCISOR_INDEX = 0;
    private static final int BICUSPID_INDEX = 1;
    private static final int MISSING_INDEX = 2;
    private static final int NUMBER_OF_TOOTH_TYPES = 3;

    /**
     * Starts the program, allocates the family records, and displays the menu.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        String[] familyNames = new String[MAX_FAMILY_SIZE];
        char[][][] teeth = new char[MAX_FAMILY_SIZE]
                [NUMBER_OF_TOOTH_LAYERS][MAX_TEETH_PER_LAYER];
        int[][] toothCounts = new int[MAX_FAMILY_SIZE][NUMBER_OF_TOOTH_LAYERS];
        int familySize;

        System.out.println("Welcome to the Floridian Tooth Records");
        System.out.println("--------------------------------------");

        familySize = getFamilySize();
        getFamilyData(familySize, familyNames, teeth, toothCounts);
        runMenu(familySize, familyNames, teeth, toothCounts);
    }

    /**
     * Repeatedly prompts for a family size from 1 through MAX_FAMILY_SIZE.
     *
     * @return the validated family size
     */
    public static int getFamilySize() {
        int familySize;

        System.out.printf("%-44s : ",
                "Please enter number of people in the family");
        familySize = keyboard.nextInt();

        while (familySize < 1 || familySize > MAX_FAMILY_SIZE) {
            System.out.printf("%-44s : ",
                    "Invalid number of people, try again");
            familySize = keyboard.nextInt();
        }
        return familySize;
    }

    /**
     * Collects the names and upper/lower tooth records for every family member.
     * Only recorded positions are stored and tracked in toothCounts.
     *
     * @param familySize number of family members
     * @param familyNames array to receive family member names
     * @param teeth three-dimensional array to receive tooth types
     * @param toothCounts recorded number of teeth for each member and layer
     */
    public static void getFamilyData(int familySize, String[] familyNames,
                                     char[][][] teeth, int[][] toothCounts) {
        int memberIndex;
        int layer;
        int toothIndex;
        String memberName;
        String toothInput;

        // Consume the newline remaining after getFamilySize() reads an integer.
        keyboard.nextLine();

        for (memberIndex = 0; memberIndex < familySize; memberIndex++) {
            memberName = getMemberName(memberIndex + 1);
            familyNames[memberIndex] = memberName;

            for (layer = 0; layer < NUMBER_OF_TOOTH_LAYERS; layer++) {
                if (layer == 0) {
                    toothInput = getValidUpperTeeth(memberName);
                } else {
                    toothInput = getValidLowerTeeth(memberName);
                }

                toothCounts[memberIndex][layer] = toothInput.length();
                for (toothIndex = 0; toothIndex < toothInput.length(); toothIndex++) {
                    teeth[memberIndex][layer][toothIndex] =
                            toothInput.charAt(toothIndex);
                }
            }
        }
    }

    /**
     * Reads the name of one family member.
     *
     * @param memberNumber the member's displayed number, starting at 1
     * @return the entered family member name
     */
    public static String getMemberName(int memberNumber) {
        System.out.printf("%-44s : ",
                "Please enter the name for family member " + memberNumber);
        return keyboard.nextLine();
    }

    /**
     * Reads and validates the upper tooth record for a family member.
     *
     * @param memberName name used in the prompt
     * @return a validated uppercase string of upper tooth types
     */
    public static String getValidUpperTeeth(String memberName) {
        return getValidTeeth(memberName, "uppers");
    }

    /**
     * Reads and validates the lower tooth record for a family member.
     *
     * @param memberName name used in the prompt
     * @return a validated uppercase string of lower tooth types
     */
    public static String getValidLowerTeeth(String memberName) {
        return getValidTeeth(memberName, "lowers");
    }

    /**
     * Validates a tooth string, accepting I, B, and M in either case and
     * no more than MAX_TEETH_PER_LAYER characters. An empty record is allowed,
     * as in the original implementation.
     *
     * @param memberName name used in the prompt
     * @param layerName either "uppers" or "lowers"
     * @return a validated uppercase tooth string
     */
    public static String getValidTeeth(String memberName, String layerName) {
        String teethInput;
        boolean validTeeth;
        int toothIndex;
        char tooth;

        System.out.printf("%-44s : ",
                "Please enter the " + layerName + " for " + memberName);
        do {
            teethInput = keyboard.nextLine().toUpperCase();
            validTeeth = true;

            // Check character validity before length, matching sample errors.
            for (toothIndex = 0; toothIndex < teethInput.length(); toothIndex++) {
                tooth = teethInput.charAt(toothIndex);
                if (tooth != 'I' && tooth != 'B' && tooth != 'M') {
                    validTeeth = false;
                    break;
                }
            }

            if (!validTeeth) {
                System.out.printf("%-44s : ", "Invalid teeth types, try again");
            } else if (teethInput.length() > MAX_TEETH_PER_LAYER) {
                System.out.printf("%-44s : ", "Too many teeth, try again");
                validTeeth = false;
            }
        } while (!validTeeth);

        return teethInput;
    }

    /**
     * Runs menu operations until the user selects X.
     *
     * @param familySize number of family members
     * @param familyNames family member names
     * @param teeth current tooth records, updated by extraction
     * @param toothCounts recorded number of teeth for each member and layer
     */
    public static void runMenu(int familySize, String[] familyNames,
                               char[][][] teeth, int[][] toothCounts) {
        String menuOption;

        System.out.println();
        do {
            menuOption = getValidMenuOption();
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
     * Repeatedly prompts for a valid menu option, ignoring letter case.
     *
     * @return one of P, E, R, or X
     */
    public static String getValidMenuOption() {
        String menuOption;
        boolean validOption;

        System.out.printf("%-44s : ", "(P)rint, (E)xtract, (R)oot, e(X)it");
        do {
            menuOption = keyboard.nextLine().toUpperCase();
            validOption = menuOption.equals("P") || menuOption.equals("E")
                    || menuOption.equals("R") || menuOption.equals("X");
            if (!validOption) {
                System.out.printf("%-44s : ", "Invalid menu option, try again");
            }
        } while (!validOption);

        return menuOption;
    }

    /**
     * Prints names and numbered upper and lower teeth for all family members.
     *
     * @param familySize number of family members
     * @param familyNames family member names
     * @param teeth three-dimensional array containing tooth types
     * @param toothCounts recorded number of teeth for each member and layer
     */
    public static void printTeeth(int familySize, String[] familyNames,
                                  char[][][] teeth, int[][] toothCounts) {
        int memberIndex;
        int layer;
        int toothIndex;
        String layerLabel;

        System.out.println();

        for (memberIndex = 0; memberIndex < familySize; memberIndex++) {
            System.out.println(familyNames[memberIndex]);

            for (layer = 0; layer < NUMBER_OF_TOOTH_LAYERS; layer++) {
                if (layer == 0) {
                    layerLabel = "Uppers:";
                } else {
                    layerLabel = "Lowers:";
                }
                System.out.printf("  %-9s", layerLabel);

                for (toothIndex = 0;
                     toothIndex < toothCounts[memberIndex][layer]; toothIndex++) {
                    System.out.printf("%d:%c  ", toothIndex + 1,
                            teeth[memberIndex][layer][toothIndex]);
                }
                System.out.println();
            }
        }
    }

    /**
     * Coordinates extraction by validating the member, layer, and tooth,
     * then recording the selected tooth as missing.
     *
     * @param familySize number of family members
     * @param familyNames family member names
     * @param teeth dental records to update
     * @param toothCounts recorded number of teeth for each member and layer
     */
    public static void extractTooth(int familySize, String[] familyNames,
                                    char[][][] teeth, int[][] toothCounts) {
        int memberIndex;
        int layer;
        int toothNumber;

        memberIndex = findValidFamilyMember(familySize, familyNames);
        layer = selectToothLayer();

        if (!hasExtractableTooth(teeth, toothCounts, memberIndex, layer)) {
            System.out.println();
            System.out.println("All teeth are missing");
            return;
        }

        toothNumber = getValidToothNumber(teeth, toothCounts,
                memberIndex, layer);
        markSelectedToothAsMissing(teeth, memberIndex, layer, toothNumber);
    }

    /**
     * Searches for a family member by name and retries if no name matches.
     * Comparisons ignore uppercase/lowercase differences.
     *
     * @param familySize number of family members
     * @param familyNames names to search
     * @return index of the selected family member
     */
    public static int findValidFamilyMember(int familySize, String[] familyNames) {
        int memberIndex = -1;
        int index;
        String selectedName;

        System.out.printf("%-44s : ", "Which family member");
        do {
            selectedName = keyboard.nextLine();
            for (index = 0 ; index < familySize; index++) {
                if (selectedName.equalsIgnoreCase(familyNames[index])) {
                    memberIndex = index;
                    break;
                }
            }
            if (memberIndex == -1) {
                System.out.printf("%-44s : ",
                        "Invalid family member, try again");
            }
        } while (memberIndex == -1);

        return memberIndex;
    }

    /**
     * Repeatedly requests an upper/lower tooth layer.
     *
     * @return 0 for upper teeth, or 1 for lower teeth
     */
    public static int selectToothLayer() {
        String selectedLayer;

        System.out.printf("%-44s : ", "Which tooth layer (U)pper or (L)ower");
        do {
            selectedLayer = keyboard.nextLine().toUpperCase();
            if (!selectedLayer.equals("U") && !selectedLayer.equals("L")) {
                System.out.printf("%-44s : ", "Invalid layer, try again");
            }
        } while (!selectedLayer.equals("U") && !selectedLayer.equals("L"));

        if (selectedLayer.equals("U")) {
            return 0;
        }
        return 1;
    }

    /**
     * Checks whether the selected layer contains a tooth other than M.
     * Also handles layers with no recorded teeth.
     *
     * @param teeth recorded tooth types
     * @param toothCounts recorded number of teeth for each member and layer
     * @param memberIndex index of the selected family member
     * @param layer index of the selected tooth layer
     * @return true if there is at least one extractable tooth
     */
    public static boolean hasExtractableTooth(char[][][] teeth, int[][] toothCounts,
                                              int memberIndex, int layer) {
        int toothIndex;

        for (toothIndex = 0; toothIndex < toothCounts[memberIndex][layer]; toothIndex++) {
            if (teeth[memberIndex][layer][toothIndex] != 'M') {
                return true;
            }
        }
        return false;
    }

    /**
     * Requests a valid tooth number, rejecting numbers outside the recorded
     * range or corresponding to a missing tooth.
     *
     * @param teeth recorded tooth types
     * @param toothCounts recorded number of teeth for each member and layer
     * @param memberIndex index of the selected family member
     * @param layer index of the selected tooth layer
     * @return the selected one-based tooth number
     */
    public static int getValidToothNumber(char[][][] teeth, int[][] toothCounts,
                                          int memberIndex, int layer) {
        int toothNumber;
        boolean validTooth;

        System.out.printf("%-44s : ", "Which tooth number ");
        do {
            validTooth = false;
            toothNumber = keyboard.nextInt();
            if (toothNumber < 1 || toothNumber > toothCounts[memberIndex][layer]) {
                System.out.printf("%-44s : ", "Invalid tooth number, try again");
            } else if (!checkToothIsPresent(teeth, memberIndex, layer, toothNumber)) {
                System.out.printf("%-44s : ", "Missing tooth, try again");
            } else {
                validTooth = true;
            }
        } while (!validTooth);

        // Consume the newline before the menu next reads a full line.
        keyboard.nextLine();
        return toothNumber;
    }

    /**
     * Determines whether the selected, in-range tooth is present.
     *
     * @param teeth recorded tooth types
     * @param memberIndex index of the selected family member
     * @param layer index of the selected tooth layer
     * @param toothNumber selected tooth number, starting at 1
     * @return true if the selected tooth is not marked M
     */
    public static boolean checkToothIsPresent(char[][][] teeth, int memberIndex,
                                              int layer, int toothNumber) {
        return teeth[memberIndex][layer][toothNumber - 1] != 'M';
    }

    /**
     * Marks an extracted tooth as missing without changing its tooth number.
     *
     * @param teeth dental records to update
     * @param memberIndex index of the selected family member
     * @param layer index of the selected tooth layer
     * @param toothNumber selected tooth number, starting at 1
     */
    public static void markSelectedToothAsMissing(char[][][] teeth, int memberIndex,
                                                  int layer, int toothNumber) {
        // Tooth numbers are one-based; array indexes are zero-based.
        teeth[memberIndex][layer][toothNumber - 1] = 'M';
    }

    /**
     * Counts the family's tooth types, calculates root canal indices,
     * and displays the results.
     *
     * @param familySize number of family members
     * @param teeth recorded tooth types
     * @param toothCounts recorded number of teeth for each member and layer
     */
    public static void calculateRoots(int familySize, char[][][] teeth,
                                      int[][] toothCounts) {
        int[] toothTypeTotals = countAllTeeth(familySize, teeth, toothCounts);
        double[] roots = calculateQuadraticRoots(toothTypeTotals);
        displayRootCanalIndices(toothTypeTotals, roots);
    }

    /**
     * Counts incisors, bicuspids, and missing teeth across all recorded layers.
     *
     * @param familySize number of family members
     * @param teeth recorded tooth types
     * @param toothCounts recorded number of teeth for each member and layer
     * @return counts stored in I, B, M order
     */
    public static int[] countAllTeeth(int familySize, char[][][] teeth,
                                      int[][] toothCounts) {
        int[] totals = new int[NUMBER_OF_TOOTH_TYPES];
        int memberIndex;
        int layer;
        int toothIndex;
        char tooth;

        for (memberIndex = 0; memberIndex < familySize; memberIndex++) {
            for (layer = 0; layer < NUMBER_OF_TOOTH_LAYERS; layer++) {
                for (toothIndex = 0;
                     toothIndex < toothCounts[memberIndex][layer]; toothIndex++) {
                    tooth = teeth[memberIndex][layer][toothIndex];
                    if (tooth == 'I') {
                        totals[INCISOR_INDEX]++;
                    } else if (tooth == 'B') {
                        totals[BICUSPID_INDEX]++;
                    } else if (tooth == 'M') {
                        totals[MISSING_INDEX]++;
                    }
                }
            }
        }
        return totals;
    }

    /**
     * Solves Ix^2 + Bx - M = 0 using tooth counts as coefficients.
     * A linear case returns one root; a case without a unique finite root
     * returns an empty array and is interpreted by the display method.
     *
     * @param toothTypeTotals tooth counts in I, B, M order
     * @return two roots for a quadratic, one for a linear case, or an empty array
     */
    public static double[] calculateQuadraticRoots(int[] toothTypeTotals) {
        int iCount = toothTypeTotals[INCISOR_INDEX];
        int bCount = toothTypeTotals[BICUSPID_INDEX];
        int mCount = toothTypeTotals[MISSING_INDEX];
        double discriminant;
        double root1;
        double root2;

        if (iCount > 0) {
            discriminant = Math.pow(bCount, 2) + 4.0 * iCount * mCount;
            root1 = (-bCount + Math.sqrt(discriminant)) / (2.0 * iCount);
            root2 = (-bCount - Math.sqrt(discriminant)) / (2.0 * iCount);
            return new double[]{root1, root2};
        } else if (bCount > 0) {
            return new double[]{(double) mCount / bCount};
        }
        return new double[0];
    }

    /**
     * Displays root canal indices to two decimal places, or reports
     * infinitely many solutions or no solutions for degenerate cases.
     *
     * @param toothTypeTotals tooth counts in I, B, M order
     * @param roots calculated numerical roots, if any
     */
    public static void displayRootCanalIndices(int[] toothTypeTotals, double[] roots) {
        if (roots.length == 2) {
            System.out.printf("%-22s%.2f%n", "One root canal at", roots[0]);
            System.out.printf("%-22s%.2f%n", "Another root canal at", roots[1]);
        } else if (roots.length == 1) {
            System.out.printf("One root canal at   %.2f%n", roots[0]);
        } else if (toothTypeTotals[MISSING_INDEX] == 0) {
            System.out.println("Infinitely many solutions");
        } else {
            System.out.println("No Solutions");
        }
    }
}
