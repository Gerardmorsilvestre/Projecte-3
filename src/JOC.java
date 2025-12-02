public class JOC {

    public static void main(String[] args) {
        int vidaMax = 100;
        int opcio = -1;
        System.out.println("Joc:");

        Menu m = new Menu ("Fight", "Pokemon", "Object", "Run");
        barraVida v1 = new barraVida (vidaMax, "Pokemon1");

        System.out.println();
        m.Mostrar(opcio);
        
        v1.printBar();
        
        v1.takeLife(10);
        v1.printBar();
        
        v1.takeLife(85);
        v1.printBar();
        
        v1.restoreLife(10000);
        v1.printBar();
        
        v1.restoreLife(10);
        v1.printBar();
        
        v1.takeLife(44);
        v1.printBar();
        
        v1.takeLife(40);
        v1.printBar();
        
        System.out.println();
        m.Mostrar(opcio);
        
        
        
        
        

        
    }
}
