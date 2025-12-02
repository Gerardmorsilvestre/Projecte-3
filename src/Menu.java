import java.util.Scanner;
public class Menu {

    // Atributs
    String op1, op2, op3, op4;

    // Constructor
    public Menu(String op1, String op2, String op3, String op4) {
        this.op1 = op1;
        this.op2 = op2;
        this.op3 = op3;
        this.op4 = op4;
    }

    public int triaOpcio(){
        Scanner as = new Scanner(System.in);

        return as.nextInt();
    }

    public void Mostrar(int opcio){
        System.out.print("1 " + op1);
        System.out.println(" 2 " + op2);
        System.out.print("3 " + op3);
        System.out.println(" 4 " + op4);

         System.out.println();

    }


}
