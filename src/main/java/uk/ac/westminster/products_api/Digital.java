package uk.ac.westminster.products_api;

public class Digital extends Product {

    // Private fields
    private String downloadLink;
    private String fileFormat;

    // Default constructor
    public Digital() {
    }

    // Parameterized constructor
    public Digital(Long id, String name, double price,
                   String downloadLink, String fileFormat) {

        super(id, name, price);

        this.downloadLink = downloadLink;
        this.fileFormat = fileFormat;
    }

    // Getter and Setter for downloadLink
    public String getDownloadLink() {
        return downloadLink;
    }

    public void setDownloadLink(String downloadLink) {
        this.downloadLink = downloadLink;
    }

    // Getter and Setter for fileFormat
    public String getFileFormat() {
        return fileFormat;
    }

    public void setFileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
    }
}