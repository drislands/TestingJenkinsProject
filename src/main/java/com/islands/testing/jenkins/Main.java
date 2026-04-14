package com.islands.testing.jenkins;

public class Main {
    public static void main(String[] args) {
        int x = 10;
        int y = 5;
        System.out.printf("You are adding %d and %d%n",x,y);
        int goodResult = basicAddition(x,y);
        int badResult  = brokenAddition(x,y);
        System.out.printf("Here is the good answer: %s%n",goodResult);
        System.out.printf("Here is the bad answer: %s%n",badResult);
    }

    public static int basicAddition(int x,int y) {
        return x + y;
    }

    public static int brokenAddition(int x,int y) {
        return x - y;
    }
}
