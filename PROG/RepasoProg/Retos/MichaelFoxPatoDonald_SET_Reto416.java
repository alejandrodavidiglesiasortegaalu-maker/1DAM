package Retos;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class MichaelFoxPatoDonald_SET_Reto416 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            int casos = sc.nextInt();
            if (casos == 0)
                break;
            sc.nextLine();
            Set<String> cumpleanos = new HashSet<>();

            String[] fechas = sc.nextLine().split(" ");            
            for (int i = 0; i < casos; i++) {
                
                String day = fechas[i].substring(0,fechas[i].indexOf("/"));    
                    fechas[i] = fechas[i].replaceFirst("/", "");
                    fechas[i] = fechas[i].replaceFirst(day, "");
                String month = fechas[i].substring(0,fechas[i].indexOf("/"));            

                if(day.length() == 1) day = "0" + day;
                if(month.length() == 1) month = "0" + month;
                
                if (!cumpleanos.add(day+"/"+month) && i < casos) {
                    System.out.println("SI");
                    break;
                } else if (i == casos - 1)
                    System.out.println("NO");                
            }

        }
        sc.close();
    }
}