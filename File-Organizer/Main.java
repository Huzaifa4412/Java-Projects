import java.io.File;
import java.util.List;
import java.util.Map;

public class Main {
    private static final Map<String, List<String>> CATEGORY_EXTS = Map.of(
            "Image", List.of("jpg", "jpeg", "png", "gif", "bmp", "webp"),
            "Video", List.of("mp4", "avi", "mkv", "mov", "wmv"),
            "Audio", List.of("mp3", "wav", "flac", "aac", "ogg"),
            "PDF", List.of("pdf"),
            "Microsoft Office", List.of("pptx", "docx", "xlsx"),
            "Executable", List.of("exe", "jar", "bat", "sh"));

    // Method to create directories based on categories
    public static void createDirectory(File mainDir, String key) {
        try {
            File newDir = new File(mainDir, key);

            if (newDir.exists()) {
                System.out.println(key + " Directory Already Exists");
            } else {
                newDir.mkdir();
                System.out.println("Created Directory: " + key);
            }

        } catch (Exception e) {
            System.out.println("Error Creating Directory: " + e);
        }
    }

    public static void main(String[] args) {

        File mainDir = new File("C:\\Users\\HUZAIFA\\Downloads"); // Adjust path as needed

        // Creating directories based on categories
        for (Map.Entry<String, List<String>> dir : CATEGORY_EXTS.entrySet()) {
            String key = dir.getKey();
            createDirectory(mainDir, key);
        }
        createDirectory(mainDir, "Other");

        // Loop through the files in the main directory
        for (File sourceDir : mainDir.listFiles()) {
            if (sourceDir.isDirectory()) {
                continue; // Skip directories
            }

            String fileName = sourceDir.getName();
            int dotIdx = fileName.lastIndexOf(".");
            String ext = fileName.substring(dotIdx + 1).toLowerCase(); // Get extension without dot

            boolean sorted = false;

            // Check file extension and move to appropriate directory
            for (Map.Entry<String, List<String>> entry : CATEGORY_EXTS.entrySet()) {
                String category = entry.getKey();
                List<String> extensions = entry.getValue();

                if (extensions.contains(ext)) {
                    File categoryDir = new File(mainDir, category);
                    File newLocation = new File(categoryDir, fileName);
                    boolean renamed = sourceDir.renameTo(newLocation);

                    if (renamed) {
                        System.out.println("Moved file: " + fileName + " to " + category);
                        sorted = true;
                        break;
                    } else {
                        System.out.println("Failed to move file: " + fileName);
                    }
                }
            }

            // If the file doesn't match any category, move it to 'Other'
            if (!sorted) {
                File otherDir = new File(mainDir, "Other");
                File newLocation = new File(otherDir, fileName);
                boolean renamed = sourceDir.renameTo(newLocation);

                if (renamed) {
                    System.out.println("Moved file: " + fileName + " to Other");
                } else {
                    System.out.println("Failed to move file: " + fileName);
                }
            }
        }
    }
}