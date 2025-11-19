package org.example.mamiferogrande;

import java.util.*;

public class Angieospina {
    public static void main(String[] args) {

        //Necesito registrar en la base de datos
        //animales, debe tener:

        //id
        //nombre
        //edad
        //fecha
        //alimento

        ArrayList<HashMap<String, Object>>mamimeferosGrandes=new ArrayList<>();
        while (true){
            Scanner leerTeclado=new Scanner(System.in);
            System.out.println("digita cualquier cosa para entrar o salir para terminar: ");
            String opcionDigitada=leerTeclado.nextLine();
            System.out.println("digitaste "+opcionDigitada);
            if (opcionDigitada.equals("salir")){
                break;

            }
            HashMap<String, Object> mamiferoGrande=new HashMap<>();
            mamiferoGrande.put("id",1);
            mamiferoGrande.put("nombre","Sofia");
            mamiferoGrande.put("edad",30);
            mamiferoGrande.put("alimento","algas");
            mamiferoGrande.put("fecha","05/02/25");

            mamimeferosGrandes.add(mamiferoGrande);
            
        }

    }
}
