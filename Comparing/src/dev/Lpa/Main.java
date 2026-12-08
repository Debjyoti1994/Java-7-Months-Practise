package dev.Lpa;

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

}

    }
}
