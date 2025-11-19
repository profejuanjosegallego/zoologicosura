package org.example.mamiferopequeño;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Scanner;

public class Alejo {
    public static void main(String[] args) {
        ArrayList<HashMap<String, Object>> mamiferosPequeños=new ArrayList<>();
        while (true){
            Scanner leerTeclado=new Scanner(System.in);
            System.out.println("digita cualquier cosa para continuar o salir para terminar: ");
            String opcionDigitada=leerTeclado.nextLine();
            System.out.println("digitaste "+opcionDigitada);
            if (opcionDigitada.equals("salir")){

                break;

            }
            HashMap<String, Object> mamiferoPequeño=new HashMap<>();
            mamiferoPequeño.put("id",12);
            mamiferoPequeño.put("nombre","goku");
            mamiferoPequeño.put("edad",12);
            mamiferoPequeño.put("alimentos","atun");
            mamiferoPequeño.put("fecha","20/03/2020");

            mamiferosPequeños.add(mamiferoPequeño);
            


        }
    }
}
