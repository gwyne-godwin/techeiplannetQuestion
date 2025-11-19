/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techeiplannetquestion3;

/**
 *
 * @author user
 */
public class SumDigitsB {
    
    
     public static int digits(String s) {
        return helper(s, 0);
    }

    private static int helper(String s, int index) {
        if (index == s.length()) {
            return 0;
        }
        int digit = s.charAt(index) - '0';
        return digit + helper(s, index + 1);
    }

    // B: digital root
    public static int sumDigitsMain(String s) {
        int sum = digits(s);
        return (sum < 10) ? sum : sumDigitsMain(String.valueOf(sum));
    }
}
