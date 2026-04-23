import java.util.Arrays;

public class BogieBinarySearch {

    public static boolean binarySearch(String[] bogieIds, String key) {

        // Handle empty array
        if (bogieIds.length == 0) return false;

        // Ensure sorted (important step)
        Arrays.sort(bogieIds);

        int low = 0;
        int high = bogieIds.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            int compare = bogieIds[mid].compareTo(key);

            if (compare == 0) {
                return true; // found
            } else if (compare < 0) {
                low = mid + 1; // go right
            } else {
                high = mid - 1; // go left
            }
        }

        return false; // not found
    }

    public static void main(String[] args) {

        String[] bogies = {"BG101","BG205","BG309","BG412","BG550"};
        String key = "BG309";

        boolean result = binarySearch(bogies, key);

        if (result) {
            System.out.println("Bogie Found");
        } else {
            System.out.println("Bogie Not Found");
        }
    }
}