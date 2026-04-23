public class BogieSearchWithException {

    public static boolean searchBogie(String[] bogieIds, String key) {

        // ✅ Fail-fast check
        if (bogieIds == null || bogieIds.length == 0) {
            throw new IllegalStateException("No bogies available in the train for search");
        }

        // 🔍 Normal Linear Search
        for (String id : bogieIds) {
            if (id.equals(key)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        String[] bogies = {"BG101","BG205","BG309"};

        try {
            boolean result = searchBogie(bogies, "BG205");

            if (result) {
                System.out.println("Bogie Found");
            } else {
                System.out.println("Bogie Not Found");
            }

        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}