/*
    Hello world multithreading versions 
    version 04 -> Runnable interface using lambda
    run the code and observe the output 
 */
package com.akshay.creation;

public class HelloWorldMultithreadingVersion04 {
    public static void main(String[] args) {
        // target for thread
        Runnable task = ()-> System.out.println("Hello World -> " + Thread.currentThread().getName());

        // thread creation
        var th1 = new Thread(task,"Thread 1");
        var th2 = new Thread(task,"Thread 2");

        // thread start
        th1.start();
        th2.start();

        // main thread work
        System.out.println("Hello World -> main thread");


    }

}
