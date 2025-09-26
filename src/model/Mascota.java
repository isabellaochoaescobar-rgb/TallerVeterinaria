package model;

public class Mascota {

    private String id;
    private String nombre;
    private String especie;
    private String raza;
    private String color;
    private double peso;
    private byte edad;
    private String [] enfermedades;

    public Mascota(String id, String nombre, String especie, String raza, String color, double peso, byte edad, String... enfermedades) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.color = color;
        this.peso = peso;
        this.edad = edad;
        this.enfermedades = enfermedades;

    }

    public String getId(){
        return id;
    }
    public void setId(String id){
        this.id = id;
    }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getEspecie(){
        return especie;
    }
    public void setEspecie(String especie){
        this.especie = especie;
    }

    public String getRaza(){
        return raza;
    }
    public void setRaza(String raza){
        this.raza = raza;
    }

    public String getColor(){
        return color;
    }
    public void setColor(String color){
        this.color = color;
    }

    public double getPeso(){
        return peso;
    }
    public void setPeso(double peso){
        this.peso = peso;
    }

    public byte getEdad(){return edad;}
    public void setEdad(byte edad){this.edad = edad;}

    public String[] getEnfermedades() {
        return enfermedades;
    }
    public void setEnfermedades(String[] enfermedades) {
        this.enfermedades = enfermedades;
    }
}
