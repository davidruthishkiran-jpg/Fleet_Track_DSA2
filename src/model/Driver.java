package model;

public class Driver {

    public int    id;
    public String name;
    public int    score;

    public Driver(int id, String name, int score) {
        this.id    = id;
        this.name  = name;
        this.score = score;
    }

    public String toString() {
        return "Driver[ID=" + id + ", Name=" + name + ", Score=" + score + "]";
    }
}
