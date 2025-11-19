/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.techeiplannetquestion1;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class TecheiPlannetQuestion1 {

    public static void main(String[] args) {
        
         Scanner sc = new Scanner(System.in);
         
        System.out.println("ener hour from 1 to 12");
        int hour = sc.nextInt();
        
        System.out.println("enter minutes from 1 to 60");
        int minute = sc.nextInt();

        try {
            TimeSet time = new TimeSet(hour, minute);
            TimeSetPage formatter = new TimeSetPage();
            System.out.println(formatter.format(time));
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
