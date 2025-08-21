package downloader;

import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;

public class DownloadThread extends Thread {

    private String url;
    private String fileName;
    private int startByte;
    private int endByte;
    private int threadId;
    private ProgressTracker progressTracker;

    // Add ProgressTracker as a constructor parameter and assign it properly
    public DownloadThread(String url, String fileName, int startByte, int endByte, int threadId, ProgressTracker progressTracker) {
        this.url = url;
        this.fileName = fileName;
        this.startByte = startByte;
        this.endByte = endByte;
        this.threadId = threadId;
        this.progressTracker = progressTracker;
    }

    @Override
    public void run() {
        try {
            HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
            String byteRange = "bytes=" + startByte + "-" + endByte;
            connection.setRequestProperty("Range", byteRange);
            connection.connect();

            int responseCode = connection.getResponseCode();
            if (responseCode != 206) {
                System.err.println("Thread " + threadId + ": Server does not support partial content. Response code: " + responseCode);
                return;
            }

            InputStream input = connection.getInputStream();
            RandomAccessFile output = new RandomAccessFile(fileName, "rw");
            output.seek(startByte);

            byte[] buffer = new byte[4096];
            int bytesRead;

            // Update progress inside this loop
            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
                if (progressTracker != null) {
                    progressTracker.updateProgress(bytesRead);
                }
            }

            output.close();
            input.close();

            System.out.println("Thread " + threadId + " finished downloading bytes: " + startByte + " to " + endByte);
        } catch (Exception e) {
            System.err.println("Thread " + threadId + " error: " + e.getMessage());
        }
    }
}
