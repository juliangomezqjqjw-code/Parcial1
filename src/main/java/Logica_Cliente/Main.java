/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Logica_Cliente;
import Logica_negocio.Computador;
import Logica_negocio.Estudiante;
import java.util.Scanner;

/**
 *
 * @author anaco
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Scanner Sc = new Scanner(System.in);
     
     // datos del estudiante 
     String nombre;
     String apellido;
     String identificacion;
     String codigo;
     String direccion;
     
     // datos del computador 
     String  serial;
     String tipoCpu;
     String procesador;
    String modelo;
    String ram;
     
    // pedimos por teclado la informacion del estudiante
        System.out.println("bienvenido al sistema la fup");
        System.out.println("informacion del estudiante");
        
        System.out.println("el nombre del estudiante es:");
        nombre = Sc.nextLine();
        System.out.println("el apellido del estudiante es:");
       apellido = Sc.nextLine();
        System.out.println("la identificacion del estudiante es:");
        identificacion = Sc.nextLine();
        System.out.println("el codigo del estudiante es :");
        codigo = Sc.nextLine();
        System.out.println("la direccion del estudiante es:");
        direccion = Sc.nextLine();
        
      // pedimos por teclado la informacion del computador
        System.out.println("informacion del computador ");
        System.out.println("el serial del computador es ");
        serial =Sc.nextLine();
        System.out.println("el tipo de cpu del computador es:");
        tipoCpu =Sc.nextLine();
     
        System.out.println("el tipo de procesador del computador  es :");
        procesador  =Sc.nextLine();
        System.out.println("el modelo del computador es :");
        modelo =Sc.nextLine();
        System.out.println("la Ram del computador es :");
        ram = Sc.nextLine();
        
        // crear los objetos de Estudiante y computador ;
        Computador objComputador = new Computador(serial, tipoCpu, procesador, modelo, ram);
        Estudiante objEstudiante  = new Estudiante(nombre, apellido, identificacion, codigo, direccion, objComputador);
        
        //mostrar informacion del estudiante 
        System.out.println("la informacion del estudiante ");
        System.out.println(" el nombre del estudiante es :"+objEstudiante.getNombre());
        System.out.println("el apellido del estudiante es  :"+objEstudiante.getApellido());
        System.out.println("la identificacion del estudiante es  :"+objEstudiante.getIdentificacion());
        System.out.println("el codigo del estudiante es  :"+objEstudiante.getCodigo());
        System.out.println("la direccion del estudiante es  :"+objEstudiante.getDireccion());
        
        // mostrar informacion del computador 
        System.out.println("la informacion del computador ");
        System.out.println("el serial del computador es  :"+objEstudiante.getObjComputador().getSerial());
        System.out.println("el tipo de cpu es   : "+objEstudiante.getObjComputador().getTipoCpu());
        System.out.println("el procesador del computador es  :"+objEstudiante.getObjComputador().getProcesador());
        System.out.println("el modelo del computador es  :"+objEstudiante.getObjComputador().getModelo());
        System.out.println("la ram del computador es  :"+objEstudiante.getObjComputador().getRam());
                
        
        
   
    
     
        
        
        
        
        
        
    }
    
}
