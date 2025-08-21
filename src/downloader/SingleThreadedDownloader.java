package downloader;

import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.net.HttpURLConnection;

public class SingleThreadedDownloader {

    public static void downloadFile(String fileURL, String savePath) {
        try (BufferedInputStream in = new BufferedInputStream(new URL(fileURL).openStream());
             FileOutputStream fileOutputStream = new FileOutputStream(savePath)) {

            byte dataBuffer[] = new byte[1024];
            int bytesRead;
            while ((bytesRead = in.read(dataBuffer, 0, 1024)) != -1) {
                fileOutputStream.write(dataBuffer, 0, bytesRead);
            }
            System.out.println("Download complete!");
        } catch (IOException e) {
            System.out.println("Download failed: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String fileURL = "https://file-examples.com/wp-content/storage/2017/10/file-example_PDF_1MB.pdf"; // Replace with your URL
        String savePath = "Downloads";              // Replace with your desired file path
        downloadFile(fileURL, savePath);
    }
}
