/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_3_comparatos2;

import java.util.Comparator;
import java.util.LinkedList;

/**
 *
 * @author brcv1
 */
public class EVA3_3_COMPARATOS2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        LinkedList<String> datos = new LinkedList();
        datos.add("hola");
        datos.add("mundo");
        datos.add("!!");
        datos.add("dos");
        System.out.println(datos);
        
        Comparator comparator = new Comparator(){
            @Override
            public int compare(Object o1, Object o2) {
              int resu = 0;
              
              String cade1 = (String)o1;
              String cade2 = (String)o2;
              resu = cade1.compareTo(cade2);
              return resu;
            }
    };
        datos.sort(comparator);
        System.out.println(datos);
    }
    
}
