package dev.Lpa;

public class Main {
    public static void main(String[] args) {
        var nationalUSParks = new Park[]{
                new Park("Yellowstone", "44.4882, -110.5916"),
                new Park("Grand Canyon", "36.0636, -112.1079"),
                new Park("Yosemite", "37.8855, -119.5360")
        };
        Layer<Park>parkLayer=new Layer<>(nationalUSParks);
        parkLayer.renderLayer();
        var majorUSRivers=new River[]{
                new River("Mississippi","47.2160, -95.2348","35.1556, -90.0659","29.1566, -89.2495"),
                new River("Missouri","45.9239, -111.498300","38.8146, -90.1218")
        };
        Layer<River>riverLayer=new Layer<>(majorUSRivers);
        riverLayer.addElements(
                new River("Colorado","40.4708, -105.8286","36.1015, -112.0892"),
                new River("Delaware","42.2026, -75.00836","39.4955, -75.5592")
        );
        riverLayer.renderLayer();
        }

//        Park mypark=new Park("Yellowstone",Mappable.stringToLatLon("44.4882, -110.5916"));
//        mypark.render();
//        River myRiver=new River("Mississippi",new double[][]{
//                {47.2160, -95.2348},
//                {35.1556, -90.0659},
//                {47.2160, -95.2348},
//                {29.1566, -89.2495},
//        });
//        myRiver.render();
//        Layer<Mappable>myList=new Layer<>();
//        myList.addElements(myRiver);
//        myList.addElements(mypark);
//        myList.renderLayer();

    }


