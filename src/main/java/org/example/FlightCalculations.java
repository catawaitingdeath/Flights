package org.example;

import lombok.SneakyThrows;

import java.io.File;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FlightCalculations {
    private List<Flight> flights;

    public FlightCalculations(File file, TicketsWrapper ticketsWrapper) {
        flights = ticketsWrapper.getTickets(file);
    }

    @SneakyThrows
    public void fillFlightsVladivostokTelAviv() {
        flights = flights.stream()
                .filter(f -> f.getOriginName().equalsIgnoreCase("Владивосток")
                             && f.getDestinationName().equalsIgnoreCase("Тель-Авив"))
                .toList();
    }

    public Map<String, Long> getMinimalTimes() {
        return flights.stream()
                .collect(Collectors.groupingBy(
                        Flight::getCarrier,
                        Collectors.collectingAndThen(
                                Collectors.minBy(Comparator.comparingLong(Flight::getTotalTime)),
                                opt -> opt.map(Flight::getTotalTime).orElse(Long.MAX_VALUE)
                        )
                ));
    }

    public double getDifference() {
        var prices = flights.stream()
                .map(Flight::getPrice)
                .sorted()
                .toList();

        var average = prices.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);

        double median;
        int size = prices.size();
        if (size % 2 == 0) {
            median = (prices.get(size / 2 - 1) + prices.get(size / 2)) / 2.0;
        } else {
            median = prices.get(size / 2);
        }

        return average - median;
    }
}
