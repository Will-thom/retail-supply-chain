package com.retail.supplychain.consolidator;

public class Application {
    public static void main(String[] args) {
        System.out.println("Consolidator started!");
        while (true) {
            try { Thread.sleep(10000); } catch (Exception e) {}
        }
    }
}