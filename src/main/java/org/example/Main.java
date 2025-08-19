package org.example;

import java.io.File;

public class Main {
    public static String LN = "\n";

    public static void main(String[] args) {
        File file = new File(args[0]);
        TicketsWrapper ticketsWrapper = new TicketsWrapper();
        FlightCalculations flightCalculations = new FlightCalculations(file, ticketsWrapper);
        flightCalculations.fillFlightsVladivostokTelAviv();
        var minTimes = flightCalculations.getMinimalTimes();
        var diff = flightCalculations.getDifference();
        var output = new StringBuilder("Минимальное время полета для каждого авиаперевозчика:")
                .append(LN);
        minTimes.forEach((carrier, minutes) -> {
            long hours = minutes / 60;
            long min = minutes % 60;
            output.append("%s: %dч %dм".formatted(carrier, hours, min))
                    .append(LN);
        });
        output.append(LN)
                .append("Разница между средней ценой и медианой: ")
                .append(diff);

        System.out.println(output);
    }
}