import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import java.awt.*;

public class Main {
  public static void main(String[] args) {  
    
    World world = new World(300,300);
    Turtle yertle = new Turtle(world);
    yertle.setShellColor(Color.PINK);
    yertle.setBodyColor(Color.PINK);
    yertle.setHeight(10);
    yertle.setWidth(10);
    yertle.setPenWidth(20);
    yertle.setName("Jeff");

    yertle.square(40, yertle);

    World world2 = new World(true);
    Turtle yertle2 = new Turtle(300,300,world2);
    yertle2.setShellColor(Color.BLACK);
    yertle2.setBodyColor(Color.BLACK);
    yertle2.setHeight(50);
    yertle2.setWidth(50);
    yertle2.setPenWidth(10);
    yertle2.setName("Geoff");

    yertle2.asterix(50,16,yertle2);

    World world3 = new World(1000,1000);
    Turtle yertle3 = new Turtle(500,500,world3);
    yertle3.setShellColor(Color.CYAN);
    yertle3.setBodyColor(Color.CYAN);
    yertle3.setHeight(80);
    yertle3.setWidth(80);
    yertle3.setPenWidth(20);
    yertle3.setName("Yeff");

    yertle3.polygon(6,140,yertle3);

    World world4 = new World(true);
    Turtle yertle4 = new Turtle(50,300,world4);
    yertle4.setShellColor(Color.ORANGE);
    yertle4.setBodyColor(Color.ORANGE);
    yertle4.setHeight(25);
    yertle4.setWidth(25);
    yertle4.setPenWidth(5);
    yertle4.setName("Jef");

    yertle4.circle(1080,yertle4);

    world.setVisible(true);
    world3.setVisible(true);

    System.out.println(yertle.getName() + ", " + yertle.getPenColor() + ", " + "square, " + yertle.getDistance(0,0)  );
    System.out.println(yertle2.getName() + ", " + yertle2.getPenColor() + ", " + "asterix, " + yertle2.getDistance(0,0)  );
    System.out.println(yertle3.getName() + ", " + yertle3.getPenColor() + ", " + "polygon, " + yertle3.getDistance(0,0)  );
    System.out.println(yertle4.getName() + ", " + yertle4.getPenColor() + ", " + "circle, " + yertle4.getDistance(0,0)  );


  }
}
