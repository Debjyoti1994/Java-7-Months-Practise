package dev.Lpa;

public class River extends Line{
    private String name;

    public River( String name,String... location) {
        super(location);
        this.name = name;
    }

//    @Override
//    public void render() {
//        System.out.printf("RENDER %s River as %s (%s)%n",name,"LINE",location());
//    }
    @Override
    public String toString() {
        return name+" River";
    }
}
