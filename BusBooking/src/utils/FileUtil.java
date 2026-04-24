package utils;

import java.io.*;
import java.util.*;

public class FileUtil {

    // 🔹 Ensure file + folder exists
    private static void ensureFileExists(String filePath) {
        try {
            File file = new File(filePath);

            // Create folder if not exists
            if (file.getParentFile() != null) {
                file.getParentFile().mkdirs();
            }

            // Create file if not exists
            if (!file.exists()) {
                file.createNewFile();
            }

        } catch (IOException e) {
            System.out.println("File creation error: " + e.getMessage());
        }
    }

    // 🔹 Write (append)
    public static void writeToFile(String file, String data) {
        ensureFileExists(file);

        try (FileWriter fw = new FileWriter(file, true)) {
            fw.write(data + "\n");
        } catch (IOException e) {
            System.out.println("File write error: " + e.getMessage());
        }
    }

    // 🔹 Read file
    public static List<String> readFile(String file) {
        ensureFileExists(file);

        List<String> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                list.add(line);
            }

        } catch (IOException e) {
            System.out.println("File read error: " + e.getMessage());
        }

        return list;
    }

    // 🔹 Rewrite file (used for cancel/update)
    public static void rewriteFile(String file, List<String> data) {
        ensureFileExists(file);

        try (FileWriter fw = new FileWriter(file, false)) {
            for (String line : data) {
                fw.write(line + "\n");
            }
        } catch (IOException e) {
            System.out.println("File rewrite error: " + e.getMessage());
        }
    }
}