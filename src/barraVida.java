import java.time.chrono.AbstractChronology;

import javax.print.attribute.standard.MediaSize.Other;

public class barraVida {

    // Atributs
    private int maxLife, minLife, maxSize, currentLife; 
    private String name;
    private char h;
    private char Alert;
    

    // Constructor
    public barraVida (int maxLife, String name){
        this.maxLife = maxLife;
        this.name = name;
        minLife = 0;
        currentLife = maxLife;
        maxSize = 20;
        h = '#';

    }
    // el set es para canviar el valor 
    // el get es para aceder al numero
    public void setCurrentLife (int currentLife){
        this.currentLife = currentLife;
    }

    // Metodos
    public void printBar(){
        System.out.println(name + " Life "+ currentLife);
        int lifeLimit = ((currentLife * maxSize)/maxLife);
        for (int i = 0; i < maxSize; i++){
            if(i < lifeLimit){
                ChangeAlert();
                System.out.print(h);
                

            } else {
                System.out.print( ' ');
            }
           
            
        }
         System.out.println();
    }

    public int takeLife (int damage){
        if (damage >= minLife){
            return currentLife -= damage;

        } else if (currentLife <= minLife){
            return currentLife = minLife;

        }  else{
            return currentLife -= damage;
        }
    }

    public int restoreLife (int life){
        if (life > maxLife){
            return currentLife = maxLife;

        } else if (currentLife >= maxLife){
            return currentLife = maxLife;

        }else {
            return currentLife += life;
        }
        
    }

    public void ChangeAlert (){
        double a = maxLife*0.2;

        if (currentLife <= a){
            h = '*';
        } else if (currentLife >= a){
            h = '#';
        }
    }

    public boolean equals(Object obj){
        boolean result = false;

        if (obj == null){
            result = false;

        } else {
            if (this == obj){
                // son el mateix objecte
                result = true;

            } else {
                if (obj instanceof barraVida other){
                    // son la mateixa classe
                    result = (this.name.equals(other.name) && this.currentLife == other.currentLife);
                } else {
                    // No son la mateixa classe
                    result = false;
                }
                    
            }
        }
        return result;
    }
    


}
