package dsa;

import model.Vehicle;

class Node {
    Vehicle vehicle;
    Node    left, right;
    Node(Vehicle v) { vehicle = v; }
}

public class AVLTree {

    public Node root;

    public Node insert(Node root, Vehicle v) {
        if (root == null) return new Node(v);
        if (v.id < root.vehicle.id)
            root.left  = insert(root.left,  v);
        else
            root.right = insert(root.right, v);
        return root;
    }

    public void display(Node root) {
        if (root != null) {
            display(root.left);
            System.out.println("  ID: " + root.vehicle.id + "  Name: " + root.vehicle.name);
            display(root.right);
        }
    }
}
