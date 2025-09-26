package model;
import model.Especialidad;

public class Veterinario {

    private String nombre;
    private String apellidos;
    private String numId;
    private String tarjetaProfesional;
    private int añosExperiencia;
    private Especialidad especialidad;
    private String telefono;
    private String correo;


    public Veterinario(String nombre, String apellidos, String numId, String tarjetaProfesional, int añosExperiencia, Especialidad especialidad, String telefono, String correo) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.numId = numId;
        this.tarjetaProfesional = tarjetaProfesional;
        this.añosExperiencia = añosExperiencia;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.correo = correo;
    }


    public String getNombre(){ return nombre;}
    public void setNombre(String nombre){ this.nombre = nombre;}

    public String getApellidos(){ return apellidos;}
    public void setApellidos(String apellidos){ this.apellidos = apellidos;}

    public String getTelefono(){ return telefono;}
    public void setTelefono(String telefono){ this.telefono = telefono;}

    public String getNumId(){ return numId;}
    public void setNumId(String numId){ this.numId = numId;}

    public String getCorreo(){ return correo;}
    public void setCorreo(String correo){ this.correo = correo;}

    public String getTarjetaProfesional(){ return tarjetaProfesional;}
    public void setTarjetaProfesional(String tarjetaProfesional){ this.tarjetaProfesional = tarjetaProfesional;}

    public int getAñosExperiencia(){ return añosExperiencia;}
    public void setAñosExperiencia(int añosExperiencia){ this.añosExperiencia = añosExperiencia;}

    public Especialidad getEspecialidad(){ return especialidad;}
    public void setEspecialidad(Especialidad especialidad){ this.especialidad = especialidad;}







}
