
package com.mycompany.hamburguesa;

public class Main {
   public static void main(String[] args) {
 
       Hamburguesa clasica = new Hamburguesa.Builder("Brioche", "Res 100%")
               .build();
 
       Hamburguesa gourmet = new Hamburguesa.Builder("Pan de Papa", "Mixta Res-Cerdo")
               .conQueso("Cheddar Ahumado")
               .conIngredientes("Cebolla caramelizada, jalapeños, tocino")
               .build();
 
       System.out.println(clasica);
       System.out.println(gourmet);
   }
}