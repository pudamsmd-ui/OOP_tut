package uk.ac.westminster.products_api;

public class DigitalProduct extends Product {
    private String downloadUrl;
    private double fileSizeMB;

    public DigitalProduct() {

    }
    // No-arg constructor required by Jackson for JSON deserialization
    public DigitalProduct(Long id,
                          String name,
                          double price,
                          String downloadUrl,
                          Double fileSizeMB) {
        // Full constructor passing shared fields to the parent via super(...)
        super(id, name, price);// MUST be the first statement
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
    }
    public String getDownloadUrl() {
        return downloadUrl;
    }

    public double getFileSizeMB() {
        return fileSizeMB;
    }
}
