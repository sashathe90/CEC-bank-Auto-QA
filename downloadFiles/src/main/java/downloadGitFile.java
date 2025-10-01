import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Instant;
import java.util.Properties;

public class downloadGitFile {

    public downloadGitFile(String userName, String password, String gitURL, String fileName) {
    }

    public static String isFileDownloaded(String fileName, int timeOut) {
        String folderName = System.getProperty("user.dir");
        File[] listOfFiles;
        int waitTillSeconds = timeOut;
        boolean fileDownloaded = false;
        String filePath = null;

        long waitTillTime = Instant.now().getEpochSecond() + waitTillSeconds;
        while (Instant.now().getEpochSecond() < waitTillTime) {
            listOfFiles = new File(folderName).listFiles();
            for (File file : listOfFiles) {
                String fl = file.getName().toLowerCase();
                if (fl.contains(fileName.toLowerCase())) {
                    fileDownloaded = true;
                    filePath = file.getAbsolutePath();
                    break;
                }
            }
            if (fileDownloaded) {
                break;
            }
        }
        return filePath;
    }

    public static void downloadFileFromGit(String username, String pass, String repoURL, String filename) {

        Properties config = new Properties();
        String configData = System.getProperty("user.dir").replace("mobileTesting", "") + "/config.properties";
        try {
            config.load(new FileInputStream(configData));
        } catch (IOException e) {
            e.printStackTrace();
        }

        String command=
                "curl -k -u "+username+":"+pass+" "+repoURL+filename+" --output "+System.getProperty("user.dir")+"/"+filename;

        ProcessBuilder processBuilder = new ProcessBuilder(command.split(" "));
        processBuilder.directory(new File(System.getProperty("user.dir")));
        try {
            Process process = processBuilder.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("File has been downloaded");
    }

    public static void main(String[] args){

        Properties config = new Properties();
        String configData = System.getProperty("user.dir").replace("mobileTesting", "") + "/config.properties";
        try {
            config.load(new FileInputStream(configData));
        } catch (IOException e) {
            e.printStackTrace();
        }

        String userName = config.getProperty("gitUser");
        String password = config.getProperty("gitPass");
        String fileName = config.getProperty("gitFile");
        String gitURL = config.getProperty("gitURL");

        downloadFileFromGit(userName, password, gitURL, fileName);
        isFileDownloaded(System.getProperty("user.dir")+"/"+fileName,60);
    }

}
