package com.workit.crawl.coolblue.data.fields.variant;

import java.util.Set;

public final class Variant {
    //TODO
    private String color;
    private String size;
    private String title;
    private String url;
    private String image;
    private String description;
    private String sku;
    private String brand;
    private String gtin13;
    private String mpn;
    private String price;
    private String wasPrice;
    private String cashBack;
    private String retailRecommendedPrice;
    private String availability;
    private String deliveryPeriod;
    private String deliveryPrice;
    private Set<String> additionalImages;

    public Variant withColor(final String color){
        this.color = color;
        return this;
    }

    public String getColor() {
        return color;
    }

    public Variant withSize(final String size){
        this.size = size;
        return this;
    }

    public String getSize() {
        return size;
    }

    public Variant withTitle(final String title) {
        this.title = title;
        return this;
    }

    public String getTitle() {
        return title;
    }

    public Variant withUrl(final String url) {
        this.url = url;
        return this;
    }

    public String getUrl() {
        return url;
    }

    public Variant withImage(final String image) {
        this.image = image;
        return this;
    }

    public String getImage() {
        return image;
    }

    public Variant withDescription(final String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Variant withSku(final String sku) {
        this.sku = sku;
        return this;
    }

    public String getSku() {
        return sku;
    }

    public Variant withBrand(final String brand) {
        this.brand = brand;
        return this;
    }

    public String getBrand() {
        return brand;
    }

    public Variant withGtin13(final String gtin13) {
        this.gtin13 = gtin13;
        return this;
    }

    public String getGtin13() {
        return gtin13;
    }

    public Variant withMpn(final String mpn) {
        this.mpn = mpn;
        return this;
    }

    public String getMpn() {
        return mpn;
    }

    public Variant withPrice(final String price) {
        this.price = price;
        return this;
    }

    public String getPrice() {
        return price;
    }

    public Variant withWasPrice(final String wasPrice) {
        this.wasPrice = wasPrice;
        return this;
    }

    public String getWasPrice() {
        return wasPrice;
    }

    public Variant withCashBack(final String cashBack) {
        this.cashBack = cashBack;
        return this;
    }

    public String getCashBack() {
        return cashBack;
    }

    public Variant withRetailRecommendedPrice(final String retailRecommendedPrice) {
        this.retailRecommendedPrice = retailRecommendedPrice;
        return this;
    }

    public String getRetailRecommendedPrice() {
        return retailRecommendedPrice;
    }

    public Variant withAvailability(final String availability) {
        this.availability = availability;
        return this;
    }

    public String getAvailability() {
        return availability;
    }

    public Variant withDeliveryPeriod(final String deliveryPeriod) {
        this.deliveryPeriod = deliveryPeriod;
        return this;
    }

    public String getDeliveryPeriod() {
        return deliveryPeriod;
    }

    public Variant withDeliveryPrice(final String deliveryPrice) {
        this.deliveryPrice = deliveryPrice;
        return this;
    }

    public String getDeliveryPrice() {
        return deliveryPrice;
    }

    public Variant withAddtionalImages(final Set<String> additionalImages){
        this.additionalImages = additionalImages;
        return this;
    }

    public Set<String> getAdditionalImages(){
        return additionalImages;
    }
}
