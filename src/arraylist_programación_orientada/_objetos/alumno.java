package arraylist_programación_orientada._objetos;
public class alumno extends persona{
    //Atributoss
    int boleta;
    //cONSTRUCTOR 
    public alumno(String nombre, String apellido_paterno, String apellido_materno, int boleta) {
        super(nombre, apellido_paterno, apellido_materno);
        this.boleta = boleta;
    }
    // GeTTERS AnD SETTeRS 
    public int getBoleta() {
        return boleta;
    }
    
    public void setBoleta(int boleta) {
        this.boleta = boleta;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido_paterno() {
        return apellido_paterno;
    }

    public void setApellido_paterno(String apellido_paterno) {
        this.apellido_paterno = apellido_paterno;
    }

    public String getApellido_materno() {
        return apellido_materno;
    }

    public void setApellido_materno(String apellido_materno) {
        this.apellido_materno = apellido_materno;
    }
    
}
