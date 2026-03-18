package com.bookmystay;

public class AddOnService {
    private String serviceId;
    private String serviceName;
    private double price;

    public AddOnService(String serviceId, String serviceName, double price) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.price = price;
    }

    public String getServiceName() { return serviceName; }
    public double getPrice() { return price; }
}