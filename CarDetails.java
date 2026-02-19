/* 
Define a class Car with two instance variables: model and year
Two member methods are:
• setDetails(): Set the details of the car.
• displayDetails(): Display the details of the car.
Now, create two objects of the Car class:
• Initialize the first object's values directly (by using the dot. operator) with model: "Toyota" and year:
2020.
• Accept the model and year through the keyboard input and set them to another object using the
setDetails() method.
Now, display the details of both cars using the displayDetails() method.
Also, check which car is newer.
*/
import java.util.*;
class Car{
    String model;
    int year;

    void setDetails(){
        Scanner gb =new Scanner(System.in);
        System.out.println("Enter model of the car and its manufacturing year:");
        model = gb.nextLine();
        year = gb.nextInt();
        gb.close();
    }

    void displayDetails(){
        System.out.println("The model of the car is "+model+" and it is manufactured in "+year);
    }
}
public class CarDetails {
    public static void main(String[] args) {
        Car gb1 = new Car();
        Car gb2 = new Car();

        gb1.model = "Toyota";
        gb1.year = 2020;

        gb2.setDetails();

        gb1.displayDetails();
        gb2.displayDetails();

        if(gb1.year>gb2.year){
            System.out.println(gb1.model+" is newer than "+gb2.model);
        }
        else if(gb2.year>gb2.year){
            System.out.println(gb2.model+" is newer than "+gb1.model);
        }
        else
            System.out.println(gb1.model+" and "+gb2.model+" are manufactured in the same year.");
    }
}
