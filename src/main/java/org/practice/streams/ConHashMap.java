package org.practice.streams;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

public class ConHashMap {

    private static class Passenger{
        private final int id;
        private final String name;
        private final String seat;

        public Passenger(int id, String name, String seat) {
            this.id = id;
            this.name = name;
            this.seat = seat;
        }

        @Override
        public String toString() {
            return "Passenger{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", seat='" + seat + '\'' +
                    '}';
        }
    }

    public static void main(String[] args) throws InterruptedException{
        ConcurrentHashMap<Integer,Passenger> passengerMap = new ConcurrentHashMap<>();

        int t = 4;
        int passPerT = 25;

        ExecutorService exService = Executors.newFixedThreadPool(t);

        IntStream.range(0,t).forEach(tIndex -> {
            exService.submit(() -> {
               int startId = tIndex * passPerT;
               int endId = startId + passPerT;
               System.out.println("Startid : " +startId+ ", endId : " + endId);
               IntStream.range(startId,endId).forEach(id -> {
                   Passenger p = new Passenger(id, "Passenger-"+id, "Seat-"+(id+1));
                   passengerMap.put(id,p);
                   System.out.println(Thread.currentThread().getName() + "added "+p);
               });
            });
        });

        exService.shutdown();
        exService.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Total passengers added: " + passengerMap.size());

    }

}
