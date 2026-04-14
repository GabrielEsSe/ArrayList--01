package arraylist_programación_orientada._objetos;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class ArrayList_Programación_Orientada_Objetos {
    public static int opc;
    public static void main(String[] args) {
        List<profesor> prof = new ArrayList<> ();
        List<alumno> alum = new ArrayList<> ();
        
        prof.add(new profesor("Norma", "Sanchez", "Perez", 89437539));
        prof.add(new profesor("Saul", "Ramiréz", "Solis", 76423423));
        prof.add(new profesor("Jeovani", "Martinez", "Acosta", 45429823));
        prof.add(new profesor("Benito", "Acosta", "Arellano", 76423423));
        
        alum.add(new alumno("Jannifer", "Sevilla", "Ticono", 20250906));
        alum.add(new alumno("Melanie", "Lopez", "Sanchez", 2025090564));
        alum.add(new alumno("Melanie", "Lopez", "Sanchez", 2025090564));
        alum.add(new alumno("Gabriel", "Escamilla", "Serrano", 2025090564));
        //Menu
        do{
            System.out.println("\n\n\n");
            System.out.println("Escoge una opción: ");
            System.out.println("1. Leer lista de alumnos");
            System.out.println("2. Leer lista de profesores");
            System.out.println("3. Agregar alumnos");
            System.out.println("4. Eliminar alumnos");
            System.out.println("5. Salir");
            System.out.println("\n\n\n");
            
            Scanner sc = new Scanner(System.in);
            if(sc.hasNextInt()){
                opc = sc.nextInt();
            } else {
                System.out.println("No es un numero entero ;c");
                sc.next();
            }
            if(opc == 1){
                System.out.println("--------------->Alumnos<---------------");
                for(int i = 0; i < alum.size(); i++){
                    System.out.println(alum.get(i).getNombre() + " " + alum.get(i).getApellido_paterno() + " " + alum.get(i).getApellido_materno());
                    
                }
            }
            if(opc == 2){
                System.out.println("--------------->Profesores<---------------");
                for(int i = 0; i < prof.size(); i++){
                    System.out.println(prof.get(i).getNombre() + " " + prof.get(i).getApellido_paterno() + " " + prof.get(i).getApellido_materno());
                }
            }
            if(opc == 3){
                System.out.println("--------------->Agregar alumnos<---------------");
                Scanner sc_dos = new Scanner(System.in);
                Scanner sc_tres = new Scanner(System.in);
                
                System.out.println("Introduce Bolete del alumnos: ");
                int boleta = sc_dos.nextInt();
                System.out.println("Introduce nombre del estudiante");
                 String nombre = sc_tres.nextLine();
                System.out.println("Introduce apellido paterno del estudiante");
                String apellido_paterno = sc_tres.nextLine();
                System.out.println("Introduce nombre del estudiante");
                String apellido_materno = sc_tres.nextLine();
                
                alum.add(new alumno(nombre, apellido_paterno, apellido_materno, boleta));
            }
            if(opc == 4){
             Scanner sc_cuatro = new Scanner(System.in);
             System.out.println("Introduce el número de boleta");
             int boleta = sc_cuatro.nextInt();
             for(int i = 0; i < alum.size(); i ++){
                 int BB = alum.get(i).getBoleta();
                 
                 if(boleta == BB){
                     alum.remove(i);
                 }
             }
            }
        }while(opc != 5);
    }
    
}
