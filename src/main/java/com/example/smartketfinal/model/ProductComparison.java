package com.example.smartketfinal.model;

public class ProductComparison {

    private String productName;

    private String currentBrand;
    private double currentPrice;

    private String alternativeBrand;
    private double alternativePrice;

    private String storeName;

    private boolean isExpensive;

    public ProductComparison(String productName,
                             String currentBrand,
                             double currentPrice,
                             String alternativeBrand,
                             double alternativePrice,
                             String storeName,
                             boolean isExpensive) {

        this.productName = productName;
        this.currentBrand = currentBrand;
        this.currentPrice = currentPrice;
        this.alternativeBrand = alternativeBrand;
        this.alternativePrice = alternativePrice;
        this.storeName = storeName;
        this.isExpensive = isExpensive;
    }

    public String getProductName() {
        return productName;
    }

    public String getCurrentBrand() {
        return currentBrand;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public String getAlternativeBrand() {
        return alternativeBrand;
    }

    public double getAlternativePrice() {
        return alternativePrice;
    }

    public String getStoreName() {
        return storeName;
    }

    public boolean isExpensive() {
        return isExpensive;
    }

    public void setExpensive(boolean expensive) {
        isExpensive = expensive;
    }
}