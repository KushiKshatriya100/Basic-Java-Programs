import stringpack;
// ✅ Ek line ka gyaan:
// StringBuilder = "Jab speed chahiye aur thread ka tension nahi hai"
// StringBuffer = "Jab threads bhi kaam kar rahe ho ek hi string pe"
// String = "Jab value fix hai, ya simple kaam hai"


public class StringTypesExample {

    // Shared StringBuffer for thread-safe logging
    static StringBuffer logBuffer = new StringBuffer();

    public static void main(String[] args) {

        // ✅ 1. String - Fixed value (immutable)
        String userName = "Khushi Kshatriya";  // String is best for fixed info
        System.out.println("User: " + userName);

        // ✅ 2. StringBuilder - Efficient string creation
        StringBuilder sentenceBuilder = new StringBuilder();
        sentenceBuilder.append("Welcome ").append(userName).append("! ");
        sentenceBuilder.append("Today is a great day to learn Java.");
        System.out.println("\nMessage: " + sentenceBuilder.toString());

        // ✅ 3. StringBuffer - Safe for multi-threaded logging
        Runnable logger = () -> {
            for (int i = 1; i <= 3; i++) {
                logBuffer.append(Thread.currentThread().getName())
                         .append(" logged message ").append(i).append("\n");
            }
        };

        Thread t1 = new Thread(logger, "Thread-1");
        Thread t2 = new Thread(logger, "Thread-2");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Print logs from StringBuffer
        System.out.println("\n--- Log Messages ---");
        System.out.println(logBuffer.toString());
    }
}
