/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package robillos_engineeringpoint;

/**
 *
 * @author ROBILLOS_CPE113
 */
public class EngineeringPoint {

    // variables for the coordinates
    private double x;
    private double y;

    public EngineeringPoint(double x, double y) {
        this.x = x;
        this.y = y;

    }
    
    // updates the x-coordinate
    public void setX(double x) {
        this.x = x;
    }
    
    // updates the x-coordinate
    public void setY(double y) {
        this.y = y;
    }

    // returns the x-coordinate
    public double getX() {
        return x;
    }
    
    // returns the y-coordinate
    public double getY() {
        return y;
    }

// calcualtion sa distance and slope  using the given formulas (distance formula and slope formula).
    // calculates and returns the distance between the current point and another point.
    public double calculateDistance(EngineeringPoint point) {
        double x = point.getX() - this.x;
        double y = point.getY() - this.y;

        return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
    }

    // calculates and returns the slope between the current point and another point.
    public double calculateSlope(EngineeringPoint point) {

        double xx = point.getX() - this.x;
        double yy = point.getY() - this.y;

        // checks if the slope is undefined kay naay cases nga pareho ug x-coordinate.
        if (xx == 0) {
            return Double.NaN;
        }

        return yy / xx;
    }
}
