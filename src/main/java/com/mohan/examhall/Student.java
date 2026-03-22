package com.mohan.examhall;

public class Student {
    private int id;
    private String name;
    private String group;

    public Student(int id, String name, String group){
        this.id = id; this.name = name; this.group = group;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getGroup(){ return group; }
    public void setName(String name){ this.name=name; }
    public void setGroup(String group){ this.group=group; }
}
