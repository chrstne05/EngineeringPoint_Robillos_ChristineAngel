/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package robillos_engineeringpoint;

import java.util.Scanner;

/**
 *
 * @author ROBILLOS_CPE113
 */
public class Robillos_EngineeringPoint {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== ENGINEERING DISTANCE AND SLOPE ANALYZER =====");

        // e-ask ang user kung how many points they want to input and it must 2 or more
        System.out.println();
        System.out.print("How many points do you want to enter? ");
        int numberOfPoints = input.nextInt();

        // if isa lang kabuok iyang gusto e-input nga coordinates kay mag pop up ni 
        if (numberOfPoints < 2) {
            System.out.println("Please enter at least 2 points.");
            input.close();
            return;
        }

        EngineeringPoint[] points = new EngineeringPoint[numberOfPoints];
        
        System.out.println();
        
        // entering the coordinates
        for (int i = 0; i < numberOfPoints; i++) {
            System.out.println();
            char pointName = (char) ('A' + i);

            System.out.println("Enter coordinates for Point " + pointName);

            System.out.print("Enter x-coordinate: ");
            double x = input.nextDouble();

            System.out.print("Enter y-coordinate: ");
            double y = input.nextDouble();

            points[i] = new EngineeringPoint(x, y);
        }

        System.out.println();
        System.out.println();

        System.out.println("===== ENTERED POINTS =====");
        
        // it will display here kung unsay gi-input nga coordinates (x , y)
        for (int i = 0; i < numberOfPoints; i++) {

            char pointName = (char) ('A' + i);

            System.out.printf("Point %c: (%.2f, %.2f)%n",
                    pointName,
                    points[i].getX(),
                    points[i].getY());
        }

        System.out.println();
        System.out.println("===== DISTANCE AND SLOPE =====");
        
        // calculation sa distance and slope, as well as display of result
        for (int i = 0; i < numberOfPoints; i++) {
            for (int j = i + 1; j < numberOfPoints; j++) {
                char A = (char) ('A' + i);
                char B = (char) ('A' + j);
                System.out.println("Point " + A + " and Point " + B);
                
                double d = points[i].calculateDistance(points[j]);
                double s = points[i].calculateSlope(points[j]);
                
                System.out.printf("Distance: %.2f units%n", d);

                if (Double.isNaN(s)) {
                    System.out.println("Slope: Undefined");
                    System.out.println();
                } else {
                    System.out.printf("Slope: %.2f%n", s);
                System.out.println();               
                }
            }
        }
    }
}
