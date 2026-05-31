package Retos;

import java.util.Scanner;

public class RECURSIVIDAD_LosDalton_Bucles_Reto245 {
    public static int[] sortMin(int absMin, int nextMin, int[] sort) {
        int[] sorted = new int[sort.length];
        boolean nexReq = false;
        sorted[0] = absMin;
        for (int s = 0; s < sorted.length; s++)
            if (sorted[s] == nextMin)
                nexReq = true;
        if (nexReq)
            for (int nm = 0; nm < sort.length; nm++) {
                if (sort[nm] == nextMin + 1) {
                    nextMin = sort[nm];
                    nexReq = false;
                }
            }
        if(nexReq) return null;

        return sortMin(absMin, nextMin, sorted);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            int bros = sc.nextInt();
            if (bros == 0)
                break;

            int brothers[] = new int[bros];
            for (int i = 0; i < bros; i++) {
                brothers[i] = sc.nextInt();
            }
            int absMin = Integer.MAX_VALUE, nextMin = Integer.MAX_VALUE;

            for (int s = 0; s < brothers.length; s++) {
                int curr = brothers[s];
                if (curr < absMin)
                    absMin = curr;
                if (curr == absMin + 1)
                    nextMin = curr;
            }
            
            brothers = sortMin(absMin, nextMin, brothers);

        for (int b2 = 0; b2 < brothers.length - 1; b2++) {
            if(brothers[b2] - brothers[b2 + 1] != 1) System.out.println("DESCONOCIDOS");
            else System.out.println("DALTON");
        }
        }

        sc.close();
    }
}
