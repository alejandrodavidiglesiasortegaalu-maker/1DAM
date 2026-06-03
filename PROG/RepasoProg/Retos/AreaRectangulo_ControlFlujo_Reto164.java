import java.util.Scanner;

public class AreaRectangulo_ControlFlujo_Reto164 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            int xii = sc.nextInt();
            int yii = sc.nextInt();

            int xsd = sc.nextInt();
                if(xsd < xii) break;
            int ysd = sc.nextInt();
                if(ysd < yii) break;
            int b = xsd - xii;
            int h = ysd - yii;
            int a = b * h;
            System.out.println(a);

        }      
    }    
}