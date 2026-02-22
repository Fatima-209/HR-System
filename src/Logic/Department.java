/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logic;

import java.io.Serializable;
//import java.util.ArrayList;

/**
 *
 * @author 202302052
 */
public class Department implements Serializable {

    private static int nextId = 1;
    private int id;
    private String name;
    private String location;

    public Department(String name, String location) {
        this.id = nextId++;
        this.name = name;
        this.location = location;
    }

    // Use this only when loading from file to preserve ID
    public static void resetIdCounter() {
        nextId = 1;
    }

// Methods to read Departments Details
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }
// Methods to Update Departments Details

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

}
