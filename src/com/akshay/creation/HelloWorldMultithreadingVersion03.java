/*
    Hello world multithreading versions 
    version 03 -> by implemeting runnable interface
    run the code and observe the output 
 */
package com.akshay.helloworld;

class MyThreadRunnable implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 50; i++) {
            System.out.println("Hello world -> MyThreadRunnable");
        }
    }

}

public class HelloWorldMultithreadingVersion03 {
    public static void main(String[] args) {
        // create MyThreadRunnable target and pass to thead to (bullet)
        MyThreadRunnable task = new MyThreadRunnable();

        var th1 = new Thread(task);
        var th2 = new Thread(task);

        th1.start();

        for (int i = 0; i < 50; i++) {
            System.out.println("Hello world -> Main Thread");
        }

        th2.start();

    }

}
