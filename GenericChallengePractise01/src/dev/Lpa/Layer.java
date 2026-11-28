package dev.Lpa;

import javax.lang.model.util.Elements;
import javax.swing.text.Element;
import java.util.ArrayList;
import java.util.List;

public class Layer<T extends Mappable>{
    private List<T>layerElements;

    public Layer(T[] layerElements) {
        this.layerElements = new ArrayList<T>(List.of(layerElements));
    }
    public void addElements(T... elements){
        layerElements.addAll(List.of(elements));
    }
    public void renderLayer(){
        for(T element:layerElements){
            element.render();
        }
    }
}
