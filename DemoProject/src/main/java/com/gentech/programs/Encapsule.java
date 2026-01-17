package com.gentech.programs;
class Parent{
    private int a;

    public void set(int a){
    this.a = a;
    }

    public int get() {
        return a;
    }
}
public class Encapsule {
    public static void main(String[] args) {
        Parent p = new Parent();
        p.set(60);
        int num =p.get();
        System.out.println(num);
    }
}
