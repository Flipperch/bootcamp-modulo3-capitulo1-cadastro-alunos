package com.flipperch.student_backend.models;

public class Course {
    //Atributos: int id, String name.
    private int id;
    private String name;

    //Método constructor
    public Course(int id, String name) {
        this.id = id;
        this.name = name;
    }
    
    public Course() {
    }
    
    //Métodos getters y setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

}
