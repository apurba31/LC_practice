package com.dsa.practice.lld;

import java.util.concurrent.atomic.AtomicLong;

public class PatternLab {
    static void check(boolean ok){
        if(!ok){
            throw new AssertionError("Test failed");
        }
    }
    static void rejects(Runnable action){
        try{
            action.run();
        } catch (IllegalArgumentException | IllegalStateException e){
            return;
        }
        throw new AssertionError("Expected exception not thrown");
    }

    //Creational | One shared identity per class loader
    static class Singleton {
        private static final Singleton INSTANCE = new Singleton();
        private final AtomicLong last = new AtomicLong();

        private Singleton() {
        }

        static Singleton getInstance() {
            return INSTANCE;
        }

        long issue() {
            return last.incrementAndGet();
        }

        static void demo() {
            var first = getInstance();
            long n = first.issue();
            check(first == getInstance() && getInstance().issue() == n + 1);
        }
    }

    static class Factory {
        static class Product {
            private final String name;

            Product(String name) {
                this.name = name;
            }

            String getName() {
                return name;
            }
        }

        static class ProductFactory {
            Product createProduct(String name) {
                return new Product(name);
            }
        }

        static void demo() {
            var factory = new ProductFactory();
            var product1 = factory.createProduct("Product 1");
            var product2 = factory.createProduct("Product 2");
            check(!product1.getName().equals(product2.getName()));
        }
    }

    

}
