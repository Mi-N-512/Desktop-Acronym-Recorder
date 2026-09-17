/*Contributor 13/08/21
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package compaccs;
import java.io.*;
import java.util.*;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class CompAccs {

    /**
     * @param args the command line arguments
     */
    public static void main(String [] args)throws IOException
      {
         PrintWriter outFile = new PrintWriter (new FileWriter("CompAccs.txt",true));
         String input = JOptionPane.showInputDialog("Enter an acronym and definition seperated by # - STOP to exit");
         
         String acronym, definition;
          
         while (!input.equalsIgnoreCase("STOP"))
         {
            Scanner scLine = new Scanner (input).useDelimiter("#");
            acronym = scLine.next();
            definition = scLine.next();
            System.out.println(acronym + "\t" + definition); 
            outFile.println(input); 
            scLine.close();
            input = JOptionPane.showInputDialog("Enter an acronym and definition seperated by # - STOP to exit");
         }
         outFile.close();
         
        
    }
    /*
    
    PrintWriter outFile = new PrintWriter (new FileWriter("CompAccs.txt",true));
         String input = JOptionPane.showInputDialog("Enter an acronym and definition seperated by #");
           outFile.println(input);
     outFile.close();
    
    how to write a textfile
    */
    
}
