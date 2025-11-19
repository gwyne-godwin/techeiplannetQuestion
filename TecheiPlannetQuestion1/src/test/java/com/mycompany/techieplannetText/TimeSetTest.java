/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techieplannetText;

import com.mycompany.techeiplannetquestion1.TimeSet;
import com.mycompany.techeiplannetquestion1.TimeSetPage;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author user
 */
public class TimeSetTest {
    
    
     private final TimeSetPage formatter = new TimeSetPage();

    @Test
    public void testOClock() {
        assertEquals("Five o’clock", formatter.format(new TimeSet(5, 0)));
    }

    @Test
    public void testOneMinutePast() {
        assertEquals("One minute past five", formatter.format(new TimeSet(5, 1)));
    }

    @Test
    public void testQuarterPast() {
        assertEquals("Quarter past five", formatter.format(new TimeSet(5, 15)));
    }

    @Test
    public void testHalfPast() {
        assertEquals("Half past five", formatter.format(new TimeSet(5, 30)));
    }

    @Test
    public void testQuarterTo() {
        assertEquals("Quarter to six", formatter.format(new TimeSet(5, 45)));
    }

    @Test
    public void testOneMinuteTo() {
        assertEquals("One minute to six", formatter.format(new TimeSet(5, 59)));
    }

    @Test
    public void testGeneralCaseTo() {
        assertEquals("Thirteen minutes to six", formatter.format(new TimeSet(5, 47)));
    }

    @Test
    public void testGeneralCasePast() {
        assertEquals("Twenty-eight minutes past five", formatter.format(new TimeSet(5, 28)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidHour() {
        new TimeSet(13, 10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidMinute() {
        new TimeSet(5, 60);
    }

    @Test
    public void testNextHourWrapAround() {
        assertEquals("One minute to one", formatter.format(new TimeSet(12, 59)));
    }
}
