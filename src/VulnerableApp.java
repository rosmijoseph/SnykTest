import java.io.*;
import java.util.Scanner;

public class VulnerableApp {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // 🔒 Mitigation for Vulnerability 1: Path Traversal
            System.out.print("Enter filename to read: ");
            String filename = scanner.nextLine();
            try {
                File baseDir = new File("data").getCanonicalFile();
                File file = new File(baseDir, filename).getCanonicalFile();
                if (!file.getPath().startsWith(baseDir.getPath())) {
                    throw new IOException("Invalid file path: Path traversal detected.");
                }
                try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                    System.out.println("File contents:");
                    String line;
                    while ((line = reader.readLine()) != null) {
                        System.out.println(line);
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading file: " + e.getMessage());
            }


            // 🔒 Mitigation for Vulnerability 2: Unsafe Reflection
            System.out.print("Enter class name to instantiate: ");
            String className = scanner.nextLine();
            try {
                // Only allow instantiation of classes from a safe list
                if (!className.equals("java.lang.String") && !className.equals("java.util.Date")) {
                    throw new ClassNotFoundException("Class not allowed: Unsafe reflection detected.");
                }
                Class<?> clazz = Class.forName(className);
                Object obj = clazz.getDeclaredConstructor().newInstance();
                System.out.println("Created instance of: " + obj.getClass().getName());
            } catch (Exception e) {
                System.out.println("Error instantiating class: " + e.getMessage());
            }
        }
    }
}
