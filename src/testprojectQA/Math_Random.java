 package testprojectQA;
 
public class Math_Random {
    public static void main(String[] args) {

         
        System.out.println("Random Numbers between 1 and 6:");

        for (int i = 1; i < 6; i++) {
            int random = (int)(Math.random() * 6) + 1;

            if (i < 6) {
                System.out.print(random + ", ");
            } else {
                System.out.print(random);
            }
        }
    }
}
