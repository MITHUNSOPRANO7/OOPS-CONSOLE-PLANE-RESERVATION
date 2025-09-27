package planeresv;

abstract class Airplane {
    private String modelNumber;
    private String airline;
    private int capacity;

    public Airplane(String modelNumber, String airline, int capacity) {
        this.modelNumber = modelNumber;
        this.airline = airline;
        this.capacity = capacity;
    }

    // Copy constructor
    public Airplane(Airplane other) {
        this.modelNumber = other.modelNumber;
        this.airline = other.airline;
        this.capacity = other.capacity;
    }

    // Getters
    public String getModelNumber() { return modelNumber; }
    public String getAirline() { return airline; }
    public int getCapacity() { return capacity; }

    // Setters
    public void setModelNumber(String modelNumber) { this.modelNumber = modelNumber; }
    public void setAirline(String airline) { this.airline = airline; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    // Abstract method
    public abstract void displayDetails();
}

