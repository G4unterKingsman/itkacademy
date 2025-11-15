package ru.gaunter;

public class Main {
    public static void main(String[] args) {

        MyStringBuilder myStringBuilder = new MyStringBuilder("asfa111");
        myStringBuilder.append('f');
        System.out.println(myStringBuilder);

        myStringBuilder.undo();
        System.out.println(myStringBuilder);

        myStringBuilder.reverse();
        System.out.println(myStringBuilder);

        myStringBuilder.undo();
        System.out.println(myStringBuilder);

        char rr = myStringBuilder.charAt(3);
        System.out.println(rr);
    }
}