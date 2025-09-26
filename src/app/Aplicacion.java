package app;


import jdk.nashorn.internal.scripts.JO;
import model.Mascota;
import model.Veterinaria;

import javax.swing.*;

public class Aplicacion {

    public static void main(String[] args) {


        Veterinaria miVeterinaria = new Veterinaria("Nisa Bulevar", "Veterinaria Shaggy", "12");
        boolean ejecucion = true;
        while (ejecucion == true) {
            int opcion = Integer.parseInt(JOptionPane.showInputDialog(null, "Hola, somos la veterinaria Shaggy.\nElige una de las siguientes opciones:\n 1. Actualizar \n 2. Buscar \n 3. Eliminar \n 4.Registrar \n 5. Salir"));
            if (opcion == 1) {
                String[] actualizaciones = {"Nombre", "Especie", "Raza", "Color", "Peso", "Edad", "Enfermedades"};
                int opciones = Integer.valueOf(JOptionPane.showOptionDialog(null, "Elige el dato que deseas actualizar:", "Elegir", 0, JOptionPane.QUESTION_MESSAGE, null, actualizaciones, "Edad"));
                switch (opciones) {
                    case 0:
                        actualizarNombre();
                        break;
                    case 1:
                        actualizarEspecie();
                        break;
                    case 2:
                        actualizarRaza();
                        break;
                    case 3:
                        actualizarColor();
                        break;
                    case 4:
                        actualizarPeso();
                        break;
                    case 5:
                        actualizarEdad();
                        break;
                    case 6:
                        actualizarEnfermedades();
                        break;
                }
            } else if (opcion == 2) {
                buscarUnaMascota();
            } else if (opcion == 3) {
                eliminarUnaMascota();
            } else if (opcion == 4) {
                recibirDatosMascota();
            } else {
                ejecucion = false;
            }
        }

    }


    public static void recibirDatosMascota() {
        Veterinaria miVeterinaria = new Veterinaria("Nisa Bulevar", "Veterinaria Shaggy", "12");
        int cantidadMascotas = Integer.valueOf(JOptionPane.showInputDialog(null, "Ingrese la cantidad de mascotas a registrar:"));

        for (int i = 0; i < cantidadMascotas; i++) {
            String id = JOptionPane.showInputDialog(null, "Ingrese el código de la mascota");
            String nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre de la mascota");
            String especie = JOptionPane.showInputDialog(null, "Ingrese la especie de la mascota");
            String raza = JOptionPane.showInputDialog(null, "Ingrese la raza de la mascota");
            String color = JOptionPane.showInputDialog(null, "Ingrese el color de la mascota");
            double peso = Double.valueOf(JOptionPane.showInputDialog(null, "Ingrese el peso de la mascota"));
            byte edad = Byte.valueOf(JOptionPane.showInputDialog(null, "Ingrese la edad de la mascota"));
            int tieneEnfermedades = JOptionPane.showConfirmDialog(null, "¿La mascota tiene enfermedades?");
            String[] enfermedades = null;
            if (tieneEnfermedades == 0) {
                int nEnfermedades = Integer.valueOf(JOptionPane.showInputDialog(null, "¿Cuantas enfermedades tiene la mascota?"));
                enfermedades = new String[nEnfermedades];
                for (int j = 0; j < enfermedades.length; j++) {
                    enfermedades[j] = JOptionPane.showInputDialog(null, (j + 1) + "Ingrese una enfermedad:");
                }
            }
            Mascota nuevaMascota = new Mascota(id, nombre, especie, raza, color, peso, edad, enfermedades);
            miVeterinaria.registrarMascota(nuevaMascota);
        }

    }

    public static void eliminarUnaMascota() {
        String codigo = JOptionPane.showInputDialog(null, "Ingrese el código de la mascota que desea eliminar:");
        Veterinaria miVeterinaria = new Veterinaria("Nisa Bulevar", "Veterinaria Shaggy", "12");
        miVeterinaria.eliminarMascota(codigo);
    }

    public static void buscarUnaMascota() {
        String codigo = JOptionPane.showInputDialog(null, "Ingrese el código de la mascota que desea buscar:");
        Veterinaria miVeterinaria = new Veterinaria("Nisa Bulevar", "Veterinaria Shaggy", "12");
        miVeterinaria.buscarMascota(codigo);
    }

    public static void actualizarNombre(){
        String codigo = JOptionPane.showInputDialog(null, "Ingrese el código de la mascota:");
        String cambio = JOptionPane.showInputDialog(null, "¿Por cual nombre desea cambiar?");
        Veterinaria miVeterinaria = new Veterinaria("Nisa Bulevar", "Veterinaria Shaggy", "12");
        miVeterinaria.actualizarNombreMascota(codigo, cambio);
    }

    public static void actualizarEspecie(){
        String codigo = JOptionPane.showInputDialog(null, "Ingrese el código de la mascota:");
        String cambio = JOptionPane.showInputDialog(null, "¿Por cual especie desea cambiar?");
        Veterinaria miVeterinaria = new Veterinaria("Nisa Bulevar", "Veterinaria Shaggy", "12");
        miVeterinaria.actualizarEspecieMascota(codigo, cambio);
    }

    public static void actualizarRaza(){
        String codigo = JOptionPane.showInputDialog(null, "Ingrese el código de la mascota:");
        String cambio = JOptionPane.showInputDialog(null, "¿Por cual raza desea cambiar?");
        Veterinaria miVeterinaria = new Veterinaria("Nisa Bulevar", "Veterinaria Shaggy", "12");
        miVeterinaria.actualizarRazaMascota(codigo, cambio);
    }

    public static void actualizarColor(){
        String codigo = JOptionPane.showInputDialog(null, "Ingrese el código de la mascota:");
        String cambio = JOptionPane.showInputDialog(null, "¿Por cual color desea cambiar?");
        Veterinaria miVeterinaria = new Veterinaria("Nisa Bulevar", "Veterinaria Shaggy", "12");
        miVeterinaria.actualizarColorMascota(codigo, cambio);
    }

    public static void actualizarPeso(){
        String codigo = JOptionPane.showInputDialog(null, "Ingrese el código de la mascota:");
        double cambio = Double.valueOf(JOptionPane.showInputDialog(null, "¿Por cual peso desea cambiar?"));
        Veterinaria miVeterinaria = new Veterinaria("Nisa Bulevar", "Veterinaria Shaggy", "12");
        miVeterinaria.actualizarPesoMascota(codigo, cambio);
    }

    public static void actualizarEdad(){
        String codigo = JOptionPane.showInputDialog(null, "Ingrese el código de la mascota:");
        byte cambio = Byte.valueOf(JOptionPane.showInputDialog(null, "¿Por cual edad desea cambiar?"));
        Veterinaria miVeterinaria = new Veterinaria("Nisa Bulevar", "Veterinaria Shaggy", "12");
        miVeterinaria.actualizarEdadMascota(codigo, cambio);
    }

    public static void actualizarEnfermedades(){
        String codigo = JOptionPane.showInputDialog(null, "Ingrese el codigo de la mascota");
        int cantidad = Integer.valueOf(JOptionPane.showInputDialog(null,"Ingrese la cantidad nueva de enfermedades:"));
        String [] enfermedadesMascota = new String [cantidad];
        for(int i = 0; i<enfermedadesMascota.length; i++){
            enfermedadesMascota[i] = JOptionPane.showInputDialog(null, "Ingrese la enfermedad:");
        }
        Veterinaria miVeterinaria = new Veterinaria("Nisa Bulevar", "Veterinaria Shaggy", "12");
        miVeterinaria.actualizarEnfermedadesMascota(codigo, enfermedadesMascota);
    }


}
