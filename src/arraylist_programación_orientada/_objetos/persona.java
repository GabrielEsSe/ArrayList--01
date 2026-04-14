package arraylist_programación_orientada._objetos;
public abstract class persona {
    protected String nombre;
    protected String apellido_paterno;
    protected String apellido_materno;
    public persona(String nombre, String apellido_paterno, String apellido_materno){
        this.nombre = nombre;
        this.apellido_paterno = apellido_paterno;
        this.apellido_materno = apellido_materno;
    }
}
