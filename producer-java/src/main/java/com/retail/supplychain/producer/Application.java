package com.retail.supplychain.producer;

public class Application {
    public static void main(String[] args) {
        System.out.println("Producer started!");
        while (true) {
            try { Thread.sleep(10000); } catch (Exception e) {}
        }
    }
}