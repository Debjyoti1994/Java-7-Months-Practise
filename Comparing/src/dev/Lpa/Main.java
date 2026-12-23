package dev.Lpa;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
Integer five=5;
Integer[] others={0,5,10,-50,50};
for (var i:others){
    int val=five.compareTo(i);
    System.out.printf("%d %s %d: compareTo=%d%n",five,
            (val==0?"==":(val<0)?"<":">"),i,val);

}
//Comparing String
        String banana="banana";
String[]fruit={"apple","banana","pear","BANANA"};
for(String s:fruit){
    int val=banana.compareTo(s);
    System.out.printf("%s %s %s: compareTo=%d%n",banana,
            (val==0?"==":(val<0)?"<":">"),s,val);
//Sorting the array
    Arrays.sort(fruit);
    System.out.println(Arrays.toString(fruit));

    System.out.println("A:"+(int)'A'+" "+"a:"+(int)'a');
    System.out.println("B:"+(int)'B'+" "+"b:"+(int)'b');
    System.out.println("P:"+(int)'P'+" "+"a:"+(int)'p');
}

Student tim=new Student("Tim");
Student[]students={new Student("Zach"),new Student("Tim"),
new Student("Ann")};
Arrays.sort(students);
        System.out.println(Arrays.toString(students));
        System.out.println("result ="+tim.compareTo(new Student("TIM")));

    }
}
class Student implements Comparable<Student> {

    private String name;

    public Student(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return  name;    }

//    @Override
//    public int compareTo(Object o) {
//        Student other=(Student)o;
////        System.out.println("Other Name="+other.name);
//        return name.compareTo(other.name);
//    }

    @Override
    public int compareTo(Student o) {
        return name.compareTo(o.name);
    }
}
