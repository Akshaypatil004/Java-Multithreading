/*
    Hello world multithreading versions 
    version 06 -> by using Thread class constructor by passing Runnable lambda as target
    , using function 
    run the code and observe the output 
 */
package com.akshay.creation;

public class HelloWorldMultithreadingVersion06 {
    public static void main(String[] args) {
        var th1 = new Thread(()-> doTask());

        th1.start();

        System.out.println("Hello world - main thread");
        
    }

    public static void doTask(){
        System.out.println("Hello world " + Thread.currentThread().getName());
    }

}
