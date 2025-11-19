/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techeiplannetquestion1;

/**
 *
 * @author user
 */
public class TimeSetPage {
    
       

    public String format(TimeSet time) {
        int h = time.getHour();
        int m = time.getMinute();

        if (m == 0) {
            return capitalize(NumWord.of(h) + " o’clock");
        }
        if (m == 15) {
            return capitalize("quarter past " + NumWord.of(h));
        }
        if (m == 30) {
            return capitalize("half past " + NumWord.of(h));
        }
        if (m == 45) {
            return capitalize("quarter to " + NumWord.of(time.getNextHour()));
        }

        if (m < 30) {
            String minuteWord = (m == 1) ? "minute" : "minutes";
            return capitalize(NumWord.of(m) + " " + minuteWord + " past " + NumWord.of(h));
        }

        int minutesTo = 60 - m;
        String minuteWord = (minutesTo == 1) ? "minute" : "minutes";
        return capitalize(NumWord.of(minutesTo) + " " + minuteWord + " to " + NumWord.of(time.getNextHour()));
    }

    private String capitalize(String s) {
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }
}


