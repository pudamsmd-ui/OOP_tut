package uk.ac.westminster.products_api;

public class DigitalProduct extends Product implements Discountable{

    private String downloadUrl;
    private double fileSizeMb;

    private double discountedPrice;


    public DigitalProduct(){}

    public DigitalProduct(Long id,String name,double price,String downloadUrl,double fileSizeMb)
    {
        super(id,name,price);

        this.downloadUrl=downloadUrl;
        this.fileSizeMb=fileSizeMb;
        this.discountedPrice = price;
    }

    public double getFileSizeMb(){
        return this.fileSizeMb;
    }
    public String getDownloadUrl(){
        return this.downloadUrl;
    }


    @Override
    public String getSummary() {
        return "Digital: " + getName()
                + " | Download: " + downloadUrl;
    }

    @Override
    public void applyDiscount(double rate) {
        if (rate < 0 || rate > 0.20) {
            throw new IllegalArgumentException("Discount must be between 0 and 20%");
        }
        this.discountedPrice = getPrice() * (1 - rate);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }

}