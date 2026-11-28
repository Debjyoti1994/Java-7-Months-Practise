package dev.Lpa;

import java.util.Arrays;

public class Park extends Point{
     private String name;


    public Park(String name,String location) {
        super(location);
        this.name = name;
    }

//    @Override
//    public void render() {
//        System.out.printf("RENDER %s PARK as %s (%s)%n",name,"POINT",location());
//    }

    @Override
    public String toString() {
        return name +" NATIONAL PARK";
    }
}
