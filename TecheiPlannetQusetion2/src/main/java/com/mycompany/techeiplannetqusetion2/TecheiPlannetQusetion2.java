/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.techeiplannetqusetion2;

import java.util.Arrays;

/**
 *
 * @author user
 */
public class TecheiPlannetQusetion2 {

    public static void main(String[] args) {
       
        DuplicateRemoval removal = new DuplicateRemoval();
        
         int[][] input = {
            {1, 3, 1, 2, 3, 4, 4, 3, 5},
            {1, 1, 1, 1, 1, 1, 1}
        };

        int[][] output = removal.removeDuplicates(input);

        for (int[] row : output) {
            System.out.println(Arrays.toString(row));
        }
        
        
    }
}
