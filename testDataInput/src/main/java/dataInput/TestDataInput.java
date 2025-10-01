package dataInput;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TestDataInput {

    public static void main(String ags[]) throws IOException {

        String inputPath = "testData.csv";
        String className = "testData";
        String fileName = "mobileTesting/src/test/resources/properties/"+className + ".properties";
        List<TestData> testdata = getTranslations(inputPath);
        BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
        writer.newLine();
        for (TestData data : testdata) {
            writer.write("\t" + data.key.replace(".","_") + "=" + data.value.replace("\"","" ) );
            writer.newLine();
        }
        writer.flush();
    }
    static class TestData {
        private String key;
        private String value;
        public TestData(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }
    public static List<TestData> getTranslations(String filePath) throws IOException {
        List<TestData> data = new ArrayList();
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        int requiredSplitedIndex = 1;
        while((line = reader.readLine()) != null) {
            String[] splited = line.split(";");
            if (splited.length < requiredSplitedIndex + 1) continue;
            String key = splited[0];
            String value = splited[requiredSplitedIndex];
            if (value.isEmpty() || value.equalsIgnoreCase("n/a")) {
                value = splited[3];
            }
            data.add(new TestData(key, value));
        }
        return data;
    }

}
