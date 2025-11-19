package org.example.Felinos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Scanner;

public class Stiven {
    public static void main(String[] args) {
        // Aquí arrancamos la lógica paso a paso
ArrayList<HashMap<String, Object>>felinos=new ArrayList<>();

        while (true) {

            Scanner LeerTeclado = new Scanner(System.in);
            System.out.println("Digita cualquier cosa para TERMINAR: ");
            String OpcionDigita=LeerTeclado.nextLine();
            System.out.println("Digitaste: "+ OpcionDigita);
            if (OpcionDigita.equals("salir" )){
                break;

            }
            HashMap<String,Object> felino=new HashMap();
            felino.put("id",7);
            felino.put("nombre","messi");
            felino.put("edad","5");
            felino.put("FechaEntro","09/05/1895");
            felino.put("alimentos","carne");

            felinos.add(felino);
            

        }






    }

}

