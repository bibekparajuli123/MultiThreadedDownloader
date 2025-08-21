package downloader;

import java.util.concurrent.atomic.AtomicInteger;

public class ProgressTracker {

    private int totalSize;
    private AtomicInteger downloadedBytes;

    public ProgressTracker(int totalSize) {
        this.totalSize = totalSize;
        this.downloadedBytes = new AtomicInteger(0);
    }

    public void updateProgress(int bytes) {
        int totalDownloaded = downloadedBytes.addAndGet(bytes);
        int progressPercent = (int) ((totalDownloaded / (float) totalSize) * 100);
        System.out.print("\rDownloaded: " + totalDownloaded + "/" + totalSize + " bytes (" + progressPercent + "%)");
    }

    public void done() {
        System.out.println("\nDownload complete!");
    }
}
