package dev.Lpa;

import java.util.Arrays;

public interface Mappable {
     void render();
     static double[] stringToLatLon(String location) {
          //for loop not redundant as only to elements in the String array
          var splits = location.split(",");
          double lat=Double.valueOf(splits[0]);
          double lng=Double.valueOf(splits[1]);
          return new double[]{lat,lng};

//          double[] googleLocation = new double[myarray.length];
//          for (int i = 0; i < splits.length; i++) {
//               googleLocation[i] = Double.parseDouble(splits[i].trim());
//
//          }
//          return googleLocation;
     }


}
abstract class Point implements Mappable {
      private double[] location;

     private String location() {
          return Arrays.toString(location);
     }

     ;

     public Point(String location) {
          this.location = Mappable.stringToLatLon(location);
     }

     @Override
     public void render() {
          System.out.println("RENDER "+this+" as POINT"+" ("+location()+")");
     }
}

abstract class Line implements Mappable {
     private double[][] location;
     private String location(){
          return Arrays.deepToString(location);
     };

     public Line(String... locations) {
          this.location=new double[locations.length][];
          int index=0;
          for (var l:locations){
               this.location[index++]=Mappable.stringToLatLon(l);
          }

     }

     @Override
     public void render() {
          System.out.println("RENDER "+this+" as LINE"+" ("+location()+")");
     }
}
