import java.util.Scanner;

public class LosDalton_Bucles_Reto245 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            int ppl = sc.nextInt();
            if (ppl == 0)
                break;

            long bros[] = new long[ppl];
            for (int b = 0; b < bros.length; b++) {
                bros[b] = sc.nextLong();
            }

            long fst = bros[0];
            long lst = bros[bros.length - 1];

            boolean dalton = true;
            if (fst > lst) {
                for (int i = 0; i < bros.length - 1; i++) {
                    if (!(bros[i] > bros[i + 1])) {
                        dalton = false;
                        break;
                    }
                }
            } else if (lst > fst) {
                for (int i = 0; i < bros.length - 1; i++) {
                    if (!(bros[i] < bros[i + 1])) {
                        dalton = false;
                        break;
                    }
                }
            } else {
                dalton = false;
            }            
            System.out.println(dalton ? "DALTON" : "DESCONOCIDOS");
        }

        sc.close();
    }
}