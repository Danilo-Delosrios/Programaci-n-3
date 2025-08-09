/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase.pkg1;

import clase.pkg1.Clases.Persona;

/**
 *
 * @author Estudiantes
 */
public class MAIN {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Persona prs=new Persona();
        prs.setCedula(655651);
        System.out.println("El valor de la cedula es "+ prs.getCedula());
        
        
        Persona p=new Persona(1326, "lamal");
    }
    
}
