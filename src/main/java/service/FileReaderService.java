package service;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class FileReaderService {
    private static final String BASE_PATH = "D:\\work1\\screen1\\";
    public static final String FILE_PATH = "D:\\work1\\Screen1\\Config1";



    // below for ..to read each file
    public String readFileContent(String fileName) throws IOException {
        Path filepath = Paths.get(BASE_PATH + fileName);
        //System.out.println("Reading file: " + filepath.toAbsolutePath());

        return Files.readString(filepath);
    }

    public Map<String, String> readConfigFile() {
        HashMap<String, String> credentialMap = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {

           /* String line;
            while ((line = br.readLine()) != null) {

                String[] parts = line.split(":");
                if (parts.length == 2) {
                    credentialMap.put(parts[0].trim(), parts[1].trim());
                }
            }*/
            // reader.close();
            String line;
            String currentUsername = null;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("username")) {
                    currentUsername = line.split(":", 2)[1].trim();
                } else if (line.startsWith("password") && currentUsername != null) {
                    String password = line.split(":", 2)[1].trim();
                    credentialMap.put(currentUsername, password);
                    currentUsername = null;
                }
            }
        } catch (IOException e) {

            e.printStackTrace();
        }
        return credentialMap;
    }


    //private static final String BASE_PATH = "D:\\work\\screen\\";
    // public static final String FILE_PATH = "D:\\work\\screen\\Config\\config.txt";
    public static void readFileContent(String username, String password) {
        int nextID = 1;
        String lastline = null;


        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                lastline = line.trim();
            }
            if (lastline.contains(":")) {
                String firstPart = lastline.split(":")[0]; // "password3"
                char lastChar = firstPart.charAt(firstPart.length() - 1); // '3'

                int lastId = Character.getNumericValue(lastChar);   // 3
                nextID = lastId + 1;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write("username" + nextID + ":" + username + System.lineSeparator());
            writer.write("password" + nextID + ":" + password + System.lineSeparator());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}

   /* public Map<String, String> readConfigFile() {
        Map<String, String> credentialMap = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            String currentUsername = null;

            while ((line = br.readLine()) != null) {
                if (line.startsWith("username")) {
                    currentUsername = line.split(":", 2)[1].trim();
                } else if (line.startsWith("password") && currentUsername != null) {
                    String password = line.split(":", 2)[1].trim();
                    credentialMap.put(currentUsername, password);
                    currentUsername = null;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return credentialMap;
    }*/

