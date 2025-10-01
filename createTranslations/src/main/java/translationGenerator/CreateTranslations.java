package translationGenerator;

import java.io.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class CreateTranslations {

    public static void main(String[] args) throws IOException {
        String userDir = System.getProperty("user.dir");
        String className = "Translations";
        String packageName = "package appObjects;";

        String inputPath1 = userDir + "/SI-Mobile-First-2_automation/mUCI_lang.csv";
        String inputPath2 = userDir + "/mUCI_lang.csv";

        if (new File(inputPath1).exists()) {
            System.out.println("Koristi se inputPath: " + inputPath1);
            String fileName1 = userDir + "/SI-Mobile-First-2_automation/mobileTesting/src/test/java/appObjects/" + className + ".java";
            List<Translation> translations = getTranslations(inputPath1);
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName1), "UTF-8"));
            writer.write(packageName + "\n" + "public class " + className + " {");
            writer.newLine();
            for (Translation translation : translations) {
                writer.write("\tpublic static final String " + translation.key.replace(".", "_") + " = \"" + translation.value.replace("\"", "") + "\"" + ";");
                writer.newLine();
            }
            writer.write("}");
            writer.flush();
            writer.close();
        } else if (new File(inputPath2).exists()) {
            System.out.println("Koristi se inputPath2: " + inputPath2);
            String fileName2 = userDir + "/mobileTesting/src/test/java/appObjects/" + className + ".java";
            List<Translation> translations = getTranslations(inputPath2);
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName2), "UTF-8"));
            writer.write(packageName + "\n" + "public class " + className + " {");
            writer.newLine();
            for (Translation translation : translations) {
                writer.write("\tpublic static final String " + translation.key.replace(".", "_") + " = \"" + translation.value.replace("\"", "") + "\"" + ";");
                writer.newLine();
            }
            writer.write("}");
            writer.flush();
            writer.close();
        } else {
            throw new IOException("Nijedna putanja za inputPath nije pronađena.");
        }

    }
    static class Translation {
        private final String key;
        private final String value;
        public Translation(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }
    public static List<Translation> getTranslations(String filePath) throws IOException {
        List<Translation> translations = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(filePath), "UTF-8"));
        String line;
        int requiredSplitedIndex = 20;
        while((line = reader.readLine()) != null) {
            String[] splited = line.split(";");
            if (splited.length < requiredSplitedIndex + 1) continue;
            String key = splited[0];
            String value = splited[requiredSplitedIndex];
            if (value.isEmpty() || value.equalsIgnoreCase("n/a")) {
                value = splited[3];
            }
            translations.add(new Translation(key, value));
        }
        return translations;
    }
}
