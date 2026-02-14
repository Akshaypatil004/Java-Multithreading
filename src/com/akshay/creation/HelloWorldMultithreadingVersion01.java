/*
    Hello world multithreading versions 
    version 01 -> by extending thread class
    run the code and observe the output 
 */
package com.akshay.helloworld;

class MyThread extends Thread{

    @Override
    public void run(){
        for(int i=0; i<50; i++){
            System.out.println("Hello World -> MyThread");
        }
    }
}

public class HelloWorldMultithreadingVersion01 {
    public static void main(String[] args) {
        // create thread object 
        Thread th = new MyThread();

        // start thread
        th.start();

        // print hello world in main thread
        for(int i=0; i<50; i++){
            System.out.println("Hello Wordl -> Main Thread");
        }
    }

}
