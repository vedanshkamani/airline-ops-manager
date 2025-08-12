package model;

public class Aircraft {
    private int id;
    private String model;
    private int businessCapacity;
    private int economyCapacity;

    public Aircraft() {}

    public Aircraft(int id, String model, int businessCapacity, int economyCapacity) {
        this.id = id;
        this.model = model;
        this.businessCapacity = businessCapacity;
        this.economyCapacity = economyCapacity;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public int getBusinessCapacity() { return businessCapacity; }
    public void setBusinessCapacity(int businessCapacity) { this.businessCapacity = businessCapacity; }
    public int getEconomyCapacity() { return economyCapacity; }
    public void setEconomyCapacity(int economyCapacity) { this.economyCapacity = economyCapacity; }
} 