/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techeiplannetquestion1;

/**
 *
 * @author user
 */
public class TimeSet {
    
        
    private final int hour;
    private final int minute;

    public TimeSet(int hour, int minute) {
        if (hour < 1 || hour > 12 || minute < 0 || minute > 59) {
            throw new IllegalArgumentException("Invalid input: hour must be 1–12 and minutes 0–59.");
        }
        this.hour = hour;
        this.minute = minute;
    }

    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }

    public int getNextHour() {
        return (hour == 12) ? 1 : hour + 1;
    }
}

    
    

