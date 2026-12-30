package com.dsa.practice.lld;

import java.util.concurrent.atomic.AtomicLong;
import java.util.LinkedHashSet;
import java.util.Set;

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
        /**
         * The abstraction used by callers. A factory method lets callers depend on
         * this contract instead of on a concrete product implementation.
         */
        interface Product {
            String getName();
        }

        /**
         * One concrete product implementation for the Factory pattern example.
         */
        static class StandardProduct implements Product {
            private final String name;

            StandardProduct(String name) {
                this.name = name;
            }

            @Override
            public String getName() {
                return name;
            }
        }

        /**
         * Declares the factory method. Subclasses decide which concrete Product
         * implementation is created.
         */
        abstract static class ProductFactory {
            abstract Product createProduct(String name);
        }

        /**
         * Concrete factory that creates StandardProduct instances.
         */
        static class StandardProductFactory extends ProductFactory {
            @Override
            Product createProduct(String name) {
                return new StandardProduct(name);
            }
        }

        /**
         * Demonstrates Factory Method through the Product abstraction.
         */
        static void demo() {
            ProductFactory factory = new StandardProductFactory();
            var product1 = factory.createProduct("Product 1");
            var product2 = factory.createProduct("Product 2");
            check(product1 instanceof StandardProduct);
            check(product2 instanceof StandardProduct);
            check("Product 1".equals(product1.getName()));
            check("Product 2".equals(product2.getName()));
            check(!product1.getName().equals(product2.getName()));
        }
    }

    static class Builder {
        /**
         * Interface Builder defines the methods for constructing parts of a complex object. It allows for step-by-step construction and can produce different representations of the object.
         */
        interface ProductBuilder {
            void setPartA(String partA);
            void setPartB(String partB);
        }

        /**
         * Concrete builder that implements the ProductBuilder interface.
         */
        static class ConcreteBuilder implements ProductBuilder {
            private String partA;
            private String partB;

            @Override
            public void setPartA(String partA) {
                this.partA = partA;
            }

            @Override
            public void setPartB(String partB) {
                this.partB = partB;
            }

            /**
             * Builds the final product.
             *
             * @return the constructed product
             */
            Product build() {
                return new Product(partA, partB);
            }
        }

        static class Product {
            private final String partA;
            private final String partB;

            Product(String partA, String partB) {
                this.partA = partA;
                this.partB = partB;
            }

            String getPartA() {
                return partA;
            }

            String getPartB() {
                return partB;
            }
        }

    }

    static class Adapter {
        /**
         * Target interface expected by the client.
         */
        interface RoundPeg {
            double getRadius();
        }

        /**
         * A peg that natively satisfies the RoundPeg contract.
         */
        static class RoundHolePeg implements RoundPeg {
            private final double radius;

            RoundHolePeg(double radius) {
                this.radius = radius;
            }

            @Override
            public double getRadius() {
                return radius;
            }
        }

        /**
         * Existing incompatible square peg.
         */
        static class SquarePeg {
            private final double width;

            SquarePeg(double width) {
                this.width = width;
            }

            double getWidth() {
                return width;
            }
        }

        /**
         * Object adapter that exposes a SquarePeg as a RoundPeg.
         * It converts the square peg's width to the radius of the smallest
         * circle that can contain it.
         */
        static class SquarePegAdapter implements RoundPeg {
            private final SquarePeg squarePeg;

            SquarePegAdapter(SquarePeg squarePeg) {
                this.squarePeg = squarePeg;
            }

            @Override
            public double getRadius() {
                return squarePeg.getWidth() * Math.sqrt(2.0) / 2.0;
            }
        }

        /**
         * Demonstrates the client using incompatible pegs through the same interface.
         */
        static void demo() {
            RoundPeg roundPeg = new RoundHolePeg(10.0);
            RoundPeg adaptedSquarePeg = new SquarePegAdapter(new SquarePeg(10.0));

            check(roundPeg.getRadius() == 10.0);
            check(Math.abs(adaptedSquarePeg.getRadius() - 7.0710678118654755) < 0.0000001);
        }
    }

    /**
     * Separates device abstractions from the implementations that control them.
     * Remotes and devices can vary independently through the Device bridge.
     */
    static class Bridge {
        /**
         * The implementation side of the bridge. Every remote communicates with
         * devices only through this interface.
         */
        interface Device {
            boolean isEnabled();

            void enable();

            void disable();

            int getVolume();

            void setVolume(int volume);
        }

        /**
         * Concrete Device implementation backed by a television.
         */
        static class Television implements Device {
            private boolean enabled;
            private int volume;

            @Override
            public boolean isEnabled() {
                return enabled;
            }

            @Override
            public void enable() {
                enabled = true;
            }

            @Override
            public void disable() {
                enabled = false;
            }

            @Override
            public int getVolume() {
                return volume;
            }

            @Override
            public void setVolume(int volume) {
                this.volume = Math.max(0, Math.min(100, volume));
            }
        }

        /**
         * Concrete Device implementation backed by a radio.
         */
        static class Radio implements Device {
            private boolean enabled;
            private int volume;

            @Override
            public boolean isEnabled() {
                return enabled;
            }

            @Override
            public void enable() {
                enabled = true;
            }

            @Override
            public void disable() {
                enabled = false;
            }

            @Override
            public int getVolume() {
                return volume;
            }

            @Override
            public void setVolume(int volume) {
                this.volume = Math.max(0, Math.min(100, volume));
            }
        }

        /**
         * Abstraction side of the bridge. It delegates device operations to the
         * implementation held in the device field.
         */
        static class Remote {
            protected final Device device;

            Remote(Device device) {
                this.device = device;
            }

            void togglePower() {
                if (device.isEnabled()) {
                    device.disable();
                } else {
                    device.enable();
                }
            }

            void volumeUp() {
                device.setVolume(device.getVolume() + 10);
            }

            void volumeDown() {
                device.setVolume(device.getVolume() - 10);
            }
        }

        /**
         * Refined abstraction that adds behavior without changing Device
         * implementations.
         */
        static class AdvancedRemote extends Remote {
            AdvancedRemote(Device device) {
                super(device);
            }

            void mute() {
                device.setVolume(0);
            }
        }

        /**
         * Demonstrates combining independent remote and device hierarchies.
         */
        static void demo() {
            Device television = new Television();
            Remote remote = new AdvancedRemote(television);

            remote.togglePower();
            remote.volumeUp();
            remote.volumeUp();

            check(television.isEnabled());
            check(television.getVolume() == 20);

            ((AdvancedRemote) remote).mute();
            check(television.getVolume() == 0);

            Device radio = new Radio();
            Remote basicRemote = new Remote(radio);
            basicRemote.togglePower();
            basicRemote.volumeDown();

            check(radio.isEnabled());
            check(radio.getVolume() == 0);
        }
    }

    static class State {
        /**
         * The behavior contract delegated by the media player. Concrete states
         * decide which operations are allowed and when to change the active state.
         */
        interface PlaybackState {
            void play(Player player);

            void pause(Player player);

            void stop(Player player);

            String getName();
        }

        /**
         * Context object that owns the current state and forwards requests to it.
         */
        static class Player {
            private PlaybackState state;
            private boolean trackStarted;

            Player() {
                this.state = new StoppedState();
            }

            void setState(PlaybackState state) {
                this.state = state;
            }

            PlaybackState getState() {
                return state;
            }

            void startTrack() {
                trackStarted = true;
            }

            void stopTrack() {
                trackStarted = false;
            }

            boolean isTrackStarted() {
                return trackStarted;
            }

            void play() {
                state.play(this);
            }

            void pause() {
                state.pause(this);
            }

            void stop() {
                state.stop(this);
            }
        }

        /**
         * Initial state: playback is inactive.
         */
        static class StoppedState implements PlaybackState {
            @Override
            public void play(Player player) {
                player.startTrack();
                player.setState(new PlayingState());
            }

            @Override
            public void pause(Player player) {
                throw new IllegalStateException("Cannot pause a stopped player");
            }

            @Override
            public void stop(Player player) {
                player.stopTrack();
            }

            @Override
            public String getName() {
                return "Stopped";
            }
        }

        /**
         * Active playback state.
         */
        static class PlayingState implements PlaybackState {
            @Override
            public void play(Player player) {
                player.startTrack();
            }

            @Override
            public void pause(Player player) {
                player.setState(new PausedState());
            }

            @Override
            public void stop(Player player) {
                player.stopTrack();
                player.setState(new StoppedState());
            }

            @Override
            public String getName() {
                return "Playing";
            }
        }

        /**
         * Temporarily suspended playback state.
         */
        static class PausedState implements PlaybackState {
            @Override
            public void play(Player player) {
                player.setState(new PlayingState());
            }

            @Override
            public void pause(Player player) {
                player.startTrack();
            }

            @Override
            public void stop(Player player) {
                player.stopTrack();
                player.setState(new StoppedState());
            }

            @Override
            public String getName() {
                return "Paused";
            }
        }

        /**
         * Demonstrates state-dependent behavior and valid state transitions.
         */
        static void demo() {
            Player player = new Player();

            check("Stopped".equals(player.getState().getName()));
            rejects(player::pause);

            player.play();
            check("Playing".equals(player.getState().getName()));
            check(player.isTrackStarted());

            player.pause();
            check("Paused".equals(player.getState().getName()));
            check(player.isTrackStarted());

            player.play();
            check("Playing".equals(player.getState().getName()));

            player.stop();
            check("Stopped".equals(player.getState().getName()));
            check(!player.isTrackStarted());
        }
    }

    static class Observer {
        /**
         * Subject interface for observers that subscribe to state changes.
         */
        interface NewsPublisher {
            void subscribe(NewsSubscriber subscriber);

            void unsubscribe(NewsSubscriber subscriber);

            void publish(String headline);
        }

        /**
         * Observer interface implemented by every subscriber to this subject.
         */
        interface NewsSubscriber {
            void update(String headline);
        }

        /**
         * Concrete subject that owns the published data and notifies subscribers.
         */
        static class NewsAgency implements NewsPublisher {
            private final Set<NewsSubscriber> subscribers = new LinkedHashSet<>();
            private String latestHeadline;

            @Override
            public void subscribe(NewsSubscriber subscriber) {
                subscribers.add(subscriber);
            }

            @Override
            public void unsubscribe(NewsSubscriber subscriber) {
                subscribers.remove(subscriber);
            }

            @Override
            public void publish(String headline) {
                latestHeadline = headline;
                for (NewsSubscriber subscriber : new LinkedHashSet<>(subscribers)) {
                    subscriber.update(headline);
                }
            }

            String getLatestHeadline() {
                return latestHeadline;
            }
        }

        /**
         * Concrete observer that stores the most recently received headline.
         */
        static class NewsChannel implements NewsSubscriber {
            private final String name;
            private String latestHeadline;

            NewsChannel(String name) {
                this.name = name;
            }

            @Override
            public void update(String headline) {
                latestHeadline = headline;
            }

            String getName() {
                return name;
            }

            String getLatestHeadline() {
                return latestHeadline;
            }
        }

        /**
         * Demonstrates subscription, notification, unsubscription, and duplicate
         * subscriber protection.
         */
        static void demo() {
            NewsAgency agency = new NewsAgency();
            NewsChannel firstChannel = new NewsChannel("First");
            NewsChannel secondChannel = new NewsChannel("Second");

            agency.subscribe(firstChannel);
            agency.subscribe(firstChannel);
            agency.subscribe(secondChannel);
            agency.publish("Observer pattern implemented");

            check("Observer pattern implemented".equals(agency.getLatestHeadline()));
            check("Observer pattern implemented".equals(firstChannel.getLatestHeadline()));
            check("Observer pattern implemented".equals(secondChannel.getLatestHeadline()));

            agency.unsubscribe(firstChannel);
            agency.publish("Subscription changed");

            check("Subscription changed".equals(agency.getLatestHeadline()));
            check("Observer pattern implemented".equals(firstChannel.getLatestHeadline()));
            check("Subscription changed".equals(secondChannel.getLatestHeadline()));
        }
    }

    static class Decorator {
        /**
         * Component interface shared by the base object and every decorator.
         * It allows decorators to be used anywhere a plain coffee can be used.
         */
        interface Coffee {
            /**
             * Returns the description of the coffee and all applied additions.
             *
             * @return a human-readable description
             */
            String getDescription();

            /**
             * Calculates the total cost of the coffee and applied additions.
             *
             * @return the total cost
             */
            double getCost();
        }

        /**
         * Concrete component representing the unmodified base coffee.
         */
        static class SimpleCoffee implements Coffee {
            /**
             * {@inheritDoc}
             */
            @Override
            public String getDescription() {
                return "Simple coffee";
            }

            /**
             * {@inheritDoc}
             */
            @Override
            public double getCost() {
                return 5.0;
            }
        }

        /**
         * Base decorator that wraps a Coffee component and delegates the core
         * operations to it. Subclasses add behavior before or after delegation.
         */
        abstract static class CoffeeDecorator implements Coffee {
            /**
             * The wrapped component.
             */
            protected final Coffee wrappedCoffee;

            /**
             * Creates a decorator around the supplied coffee component.
             *
             * @param wrappedCoffee coffee instance to decorate
             */
            CoffeeDecorator(Coffee wrappedCoffee) {
                this.wrappedCoffee = wrappedCoffee;
            }
        }

        /**
         * Concrete decorator that adds milk to a wrapped coffee.
         */
        static class MilkDecorator extends CoffeeDecorator {
            /**
             * Creates a milk decorator around the supplied coffee.
             *
             * @param wrappedCoffee coffee instance to decorate
             */
            MilkDecorator(Coffee wrappedCoffee) {
                super(wrappedCoffee);
            }

            /**
             * {@inheritDoc}
             */
            @Override
            public String getDescription() {
                return wrappedCoffee.getDescription() + ", with milk";
            }

            /**
             * {@inheritDoc}
             */
            @Override
            public double getCost() {
                return wrappedCoffee.getCost() + 1.5;
            }
        }

        /**
         * Concrete decorator that adds sugar to a wrapped coffee.
         */
        static class SugarDecorator extends CoffeeDecorator {
            /**
             * Creates a sugar decorator around the supplied coffee.
             *
             * @param wrappedCoffee coffee instance to decorate
             */
            SugarDecorator(Coffee wrappedCoffee) {
                super(wrappedCoffee);
            }

            /**
             * {@inheritDoc}
             */
            @Override
            public String getDescription() {
                return wrappedCoffee.getDescription() + ", with sugar";
            }

            /**
             * {@inheritDoc}
             */
            @Override
            public double getCost() {
                return wrappedCoffee.getCost() + 0.5;
            }
        }

        /**
         * Demonstrates composing independent decorators around a simple coffee.
         */
        static void demo() {
            Coffee coffee = new SimpleCoffee();
            check("Simple coffee".equals(coffee.getDescription()));
            check(coffee.getCost() == 5.0);

            Coffee milkCoffee = new MilkDecorator(coffee);
            check("Simple coffee, with milk".equals(milkCoffee.getDescription()));
            check(milkCoffee.getCost() == 6.5);

            Coffee milkAndSugarCoffee = new SugarDecorator(milkCoffee);
            check("Simple coffee, with milk, with sugar"
                    .equals(milkAndSugarCoffee.getDescription()));
            check(milkAndSugarCoffee.getCost() == 7.0);
        }
    }

}
