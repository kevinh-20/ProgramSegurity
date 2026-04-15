package ec.edu.espoch.programsegurity;

import ec.edu.espoch.programsegurity.enumeration.TypeCar;
import ec.edu.espoch.programsegurity.enumeration.TypeColor;
import ec.edu.espoch.programsegurity.enumeration.TypeFull;

public class Automobile {

    //atributos
    private String brand;
    private int model;
    private int engine;
    private int numDoors;
    private int seatingCapacity;
    private int currentSpeed = 0;
    private TypeColor color;
    private TypeCar typeCar;
    private TypeFull typefull;
    private int maximumSpeed = 100;

    //constructor
    public Automobile(String brand, int model, int engine, int numDoors, int seatingCapacity, TypeColor color, TypeCar typeCar, TypeFull typefull) {
        this.brand = brand;
        this.model = model;
        this.engine = engine;
        this.numDoors = numDoors;
        this.seatingCapacity = seatingCapacity;
        this.color = color;
        this.typeCar = typeCar;
        this.typefull = typefull;
    }

    //setter and getters 
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        this.model = model;
    }

    public int getEngine() {
        return engine;
    }

    public void setEngine(int engine) {
        this.engine = engine;
    }

    public int getNumDoors() {
        return numDoors;
    }

    public void setNumDoors(int numDoors) {
        this.numDoors = numDoors;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    public void setSeatingCapacity(int seatingCapacity) {
        this.seatingCapacity = seatingCapacity;
    }

    public int getCurrentSpeed() {
        return currentSpeed;
    }

    public void setCurrentSpeed(int currentSpeed) {
        this.currentSpeed = currentSpeed;
    }

    public TypeColor getColor() {
        return color;
    }

    public void setColor(TypeColor color) {
        this.color = color;
    }

    public TypeCar getTypeCar() {
        return typeCar;
    }

    public void setTypeCar(TypeCar typeCar) {
        this.typeCar = typeCar;
    }

    public TypeFull getTypefull() {
        return typefull;
    }

    public void setTypefull(TypeFull typefull) {
        this.typefull = typefull;
    }

    public int getMaximumSpeed() {
        return maximumSpeed;
    }

    public void setMaximumSpeed(int maximumSpeed) {
        this.maximumSpeed = maximumSpeed;
    }

}
