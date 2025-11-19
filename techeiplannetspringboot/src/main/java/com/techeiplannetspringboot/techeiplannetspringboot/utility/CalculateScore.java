/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.techeiplannetspringboot.techeiplannetspringboot.utility;

import java.util.*;
import java.util.OptionalDouble;
import java.util.stream.*;

/**
 *
 * @author godwin
 */
public class CalculateScore {
    
    public static double mean(List<Double> values) {
        
        return values.stream()
                .mapToDouble(Double::doubleValue).average().orElse(0.0);
     }
    
    
public static double median(List<Double> values) {
        List<Double> sorted = values.stream().sorted().collect(Collectors.toList());
        int n = sorted.size();
        if(n == 0) return 0.0;
        if(n % 2 == 1) return sorted.get(n/2);
        return (sorted.get(n/2 - 1) + sorted.get(n/2)) / 2.0;
}

public static OptionalDouble mode(List<Double> values) {
            if(values.isEmpty()) return OptionalDouble.empty();
            Map<Double, Long> freq =
            values.stream().collect(Collectors.groupingBy(v -> v,
            Collectors.counting()));
            long max = freq.values().stream().mapToLong(Long::longValue).max().orElse(0L);
            List<Double> modes = freq.entrySet()
                    .stream()
                    .filter(e -> e.getValue() == max)
                    .map(Map.Entry::getKey)
                    .sorted()
                    .collect(Collectors.toList());

                    return OptionalDouble.of(modes.get(0));

}
    
}
