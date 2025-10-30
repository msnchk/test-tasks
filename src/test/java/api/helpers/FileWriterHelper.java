package api.helpers;

import common.PropertyProvider;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterHelper {
   private static final String FILE_PATH = PropertyProvider.getProperty("weather.result.file");

   private FileWriterHelper() {}

    public static void saveResponseToFile(String result) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(FILE_PATH, false))) {
            bufferedWriter.write(result);
        } catch (IOException e) {
            throw new RuntimeException("Writing to the file error", e);
        }
    }
}
