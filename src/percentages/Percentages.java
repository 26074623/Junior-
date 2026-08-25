/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package percentages;

public class Percentages{
    


    public static void main(String [] args){
   

     double num01 = 2.0;
     double num02 = 5.0;


    cPercent(num01,num02);
    cPercent(num02,num01);

    }

    public static void cPercent(double x1, double y1){

        double percent = (x1/y1)*100;
        System.out.println(x1 + " is " + percent + " percent of " + y1);



    }
}