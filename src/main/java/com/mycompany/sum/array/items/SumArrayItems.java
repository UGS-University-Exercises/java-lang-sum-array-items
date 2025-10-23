/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sum.array.items;

/**
 *
 * @author isaquiassebastiao
 */
public class SumArrayItems {

    public static void main(String[] args) {
        
        int[] items = { 4, 2, 5, 10 };
    
        int total = 0;
        float average = 0;
        int min = items[0];
        int max = items[0];
        
        for(int index = 0; index < items.length; index++){
            int theItem = items[index];
            
            total += theItem;
            average = (float) (total)/items.length;
            
            if(theItem <= min){
                min = theItem;
            }
            
            if(theItem >= max){
                max = theItem;
            }
            
        }
        
        System.out.println("Total: " + total);
        System.out.println("Media: " + average);
        System.out.println("Valor minimo: " + min);
        System.out.println("Valor maximo: " + max);
    }
    
}
