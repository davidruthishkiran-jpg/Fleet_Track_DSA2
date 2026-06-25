package model;

public class Vehicle {

    public int    id;
    public String name;

    public Vehicle(int id, String name) {
        this.id   = id;
        this.name = name;
    }

    public String toString() {
        return "Vehicle[ID=" + id + ", Name=" + name + "]";
    }
}
