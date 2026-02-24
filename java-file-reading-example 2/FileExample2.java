/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fileexample2;

import java.io.*;
import java.util.Scanner;
public class FileExample2 {

   
    public static void main(String[] args ) throws Exception {
        File f=new File("course.txt");
        Scanner kb=new Scanner(f);
        while(kb.hasNext()){
            String courseName=kb.next();
            int NoOfStudents=kb.nextInt();
        
        System.out.println("course name : "+courseName+" NoOfStudents: "+NoOfStudents);
        }    
        kb.close();
            
        
        
     
    }
    
}
