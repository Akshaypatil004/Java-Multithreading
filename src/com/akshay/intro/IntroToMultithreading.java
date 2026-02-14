package com.akshay.intro;

class ExampleThread extends Thread{

    @Override
    public void run(){
        for(int i=0; i<300; i++){
            System.out.println("B"); 
        }
    }
}

public class IntroToMultithreading {
    public static void main(String[] args) {
        Thread th = new ExampleThread();

        th.start();

        for(int i=0; i<300; i++){
            System.out.println("A");
        }
    }

}
