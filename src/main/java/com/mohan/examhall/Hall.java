package com.mohan.examhall;

public class Hall {
    private int id;
    private String name;
    private int capacity;

    public Hall(int id, String name, int capacity){
        this.id=id; this.name=name; this.capacity=capacity;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public int getCapacity(){ return capacity; }
    public void setName(String name){ this.name=name; }
    public void setCapacity(int capacity){ this.capacity=capacity; }
}