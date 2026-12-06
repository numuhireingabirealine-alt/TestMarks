/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.proj5;

/**
 *
 * @author PC
 */
public class Proj5 {

    public static void main(String[] args) {

        int[] marks = {80, 45, 60, 30, 90};

        int total = 0;

        for (int mark : marks) {

            total = total + mark;

            if (mark >= 50) {
                System.out.println(mark + " - Pass");
            } else {
                System.out.println(mark + " - Fail");
            }
        }

        double average = (double) total / marks.length;

        System.out.println("Total = " + total);
        System.out.println("Average = " + average);
    }
}
