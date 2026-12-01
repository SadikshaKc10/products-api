
package uk.ac.westminster.products_api;

public class Physical extends Product {

    // Private fields
    private double fileSize;
    private boolean downloading;

    // Default constructor
    public Physical() {
    }

    // Parameterized constructor
    public Physical(Long id, String name, double price,
                    double fileSize, boolean downloading) {

        super(id, name, price);

        this.fileSize = fileSize;
        this.downloading = downloading;
    }

    // Getter and Setter for fileSize
    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
    }

    // Getter and Setter for downloading
    public boolean isDownloading() {
        return downloading;
    }

    public void setDownloading(boolean downloading) {
        this.downloading = downloading;
    }
}
