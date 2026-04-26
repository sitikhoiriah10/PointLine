/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PointLine;

/**
 *
 * @author HP
 */
public class MainPointLine {
    public static void main(String[] args) {

        Line l1 = new Line(1, 2, 3, 4);
        System.out.println(l1);

        System.out.println("Panjang garis: " + l1.getLength());

        Point p1 = new Point(5, 6);
        Point p2 = new Point(7, 8);

        Line l2 = new Line(p1, p2);
        System.out.println(l2);
    }
}
