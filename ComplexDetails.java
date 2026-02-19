/* 
Define a class called Complex with instance variables real, imag and instance methods
• void setData ()
• void display ()
• public Complex add (Complex, Complex)
Write the main method in a separate class to implement the addition of two complex
 number with the given method signature as above.
*/
import java.util.*;
class Complex{
    int real, img;

    void setData(){
        Scanner gb = new Scanner(System.in);
        System.out.println("Enter real and imaginary value of the number:");
        real = gb.nextInt();
        img = gb.nextInt();
        gb.close();
    }

    void display(){
        System.out.print("Complex number is: "+real+"+"+img+"i");
    }

    public Complex add(Complex c1, Complex c2){
        Complex c3 = new Complex();
        c3.real = c1.real+c2.real;
        c3.img = c1.img+c2.img;
        return c3;
    }
}
public class ComplexDetails {
    public static void main(String[] args) {
        Complex gb1 = new Complex();
        Complex gb2 = new Complex();
        Complex gb3 = new Complex();
        gb1.setData();
        gb1.display();
        gb2.setData();
        gb2.display();
        gb3.add(gb1, gb2);
        gb3.display();
        
    }
}
