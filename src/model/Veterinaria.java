package model;

import javax.swing.*;
import java.util.ArrayList;
import app.Aplicacion;
import jdk.nashorn.internal.scripts.JO;

public class Veterinaria {

        private String ubicacion;
        private String nombre;
        private String nit;
        private ArrayList<Mascota> listaMascota;

        public Veterinaria(String ubicación, String nombre, String nit) {
            this.ubicacion = ubicacion;
            this.nombre = nombre;
            this.nit = nit;
            this.listaMascota = new ArrayList<>();
        }


        public String getUbicacion(){return ubicacion;}
        public void setUbicacion(String ubicacion){this.ubicacion = ubicacion;}

        public String getNombre(){return nombre;}
        public void setNombre(String nombre){this.nombre = nombre;}

        public String getNit(){return nit;}
        public void setNit(String nit){this.nit = nit;}

    public ArrayList<Mascota> getListaMascota() {return listaMascota;}
    public void setListaMascota(ArrayList<Mascota> listaMascota) {this.listaMascota = listaMascota;}

    //Metodo CRUD
    /**
     * Este metodo permite registrar a una mascota en caso de que no exista
     * @param nuevaMascota
     * @return
     */

    public String registrarMascota(Mascota nuevaMascota){
            String resultado = "";
            Mascota mascotaEncontrada = null;
            mascotaEncontrada = buscarMascota(nuevaMascota.getId());

            if(mascotaEncontrada != null){
                resultado = "La mascota ya está registrada.";
            }else{
                listaMascota.add(nuevaMascota);
                resultado = "La mascota fue registrada en la veterinaria.";
            }
            JOptionPane.showMessageDialog(null, resultado);

            return resultado;
    }

    /**
     * Este metodo permite buscar una mascota
     * @param id
     * @return
     */
    public Mascota buscarMascota(String id){
        Mascota resultado = null;
        String salida = "Buscando...";

        for(int i=0;i<listaMascota.size() && resultado == null;i++) {
            Mascota auxiliar = listaMascota.get(i);
            if(auxiliar.getId().equals(id)){
                resultado = auxiliar;
                salida = "La mascota se encuentra registrada.";
            }else{
                salida = "La mascota no se encontó.";
            }
        }
        JOptionPane.showMessageDialog(null, salida);
        return resultado;

    }

    /**
     * Este metodo permite eliminar una mascota
     * @param id
     * @return
     */

    public String eliminarMascota(String id){
        Mascota mascotaEncontrada = null;
        mascotaEncontrada = buscarMascota(id);
        String resultado = "";

            if(mascotaEncontrada != null){
                listaMascota.remove(mascotaEncontrada);
                resultado = "La mascota fue eliminada correctamente.";
            }else{
                resultado = "Mascota no encontrada.";
            }
            JOptionPane.showMessageDialog(null, resultado);
            return resultado;
    }

    public void actualizarNombreMascota(String id, String nombreNuevo){

        Mascota mascotaEncontrada = null;
        mascotaEncontrada = buscarMascota(id);
        String salida = "";
        if(mascotaEncontrada != null){
            mascotaEncontrada.setNombre(nombreNuevo);
            salida = "El nombre de la mascota fue actualizado.";
        }else{
            salida = "No se encontró la mascota.";
        }
        JOptionPane.showMessageDialog(null, salida);
    }

    public void actualizarEspecieMascota(String id, String nuevaEspecie){

        Mascota mascotaEncontrada = null;
        mascotaEncontrada = buscarMascota(id);
        String salida = "";
        if(mascotaEncontrada != null){
            mascotaEncontrada.setEspecie(nuevaEspecie);
            salida = "La especie de la mascota fue actualizada.";
        }else{
            salida = "No se encontró la mascota.";
        }
        JOptionPane.showMessageDialog(null, salida);
    }

    public void actualizarRazaMascota(String id, String razaNueva){

        Mascota mascotaEncontrada = null;
        mascotaEncontrada = buscarMascota(id);
        String salida = "";
        if(mascotaEncontrada != null){
            mascotaEncontrada.setRaza(razaNueva);
            salida = "La raza de la mascota fue actualizada.";
        }else{
            salida = "No se encontró la mascota.";
        }
        JOptionPane.showMessageDialog(null, salida);
    }

    public void actualizarColorMascota(String id, String colorNuevo){

        Mascota mascotaEncontrada = null;
        mascotaEncontrada = buscarMascota(id);
        String salida = "";
        if(mascotaEncontrada != null){
            mascotaEncontrada.setColor(colorNuevo);
            salida = "El color de la mascota fue actualizado.";
        }else{
            salida = "No se encontró la mascota.";
        }
        JOptionPane.showMessageDialog(null, salida);
    }

    public void actualizarPesoMascota(String id, double pesoNuevo){

        Mascota mascotaEncontrada = null;
        mascotaEncontrada = buscarMascota(id);
        String salida = "";
        if(mascotaEncontrada != null){
            mascotaEncontrada.setPeso(pesoNuevo);
            salida = "El peso de la mascota fue actualizado.";
        }else{
            salida = "No se encontró la mascota.";
        }
        JOptionPane.showMessageDialog(null, salida);
    }

    public void actualizarEdadMascota(String id, byte edadNuevo){

        Mascota mascotaEncontrada = null;
        mascotaEncontrada = buscarMascota(id);
        String salida = "";
        if(mascotaEncontrada != null){
            mascotaEncontrada.setEdad(edadNuevo);
            salida = "La edad de la mascota fue actualizada.";
        }else{
            salida = "No se encontró la mascota.";
        }
        JOptionPane.showMessageDialog(null, salida);
    }

    public void actualizarEnfermedadesMascota(String id, String [] nuevaEnfermedades){

        Mascota mascotaEncontrada = null;
        mascotaEncontrada = buscarMascota(id);
        String salida = "";
        if(mascotaEncontrada != null){
            mascotaEncontrada.setEnfermedades(nuevaEnfermedades);
            salida = "Las enfermedades de la mascota fueron actualizadas.";
        }else{
            salida = "No se encontró la mascota.";
        }
        JOptionPane.showMessageDialog(null, salida);
    }


    }


