/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_1_ordenamiento;

/**
 *
 * @author brcv1
 */
public class EVA3_1_ORDENAMIENTO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] datos = new int[10];
        long ini,fin,tiempo;
        /*ini = System.nanoTime();
        llenar(datos);
        fin = System.nanoTime();
        tiempo = fin - ini;//tiempo en hacer el proceso
        System.out.println("Tiempo en llenar el algoritmo: " + tiempo);*/
        llenar(datos);
        imprimir(datos);
        
        //SELECTION SORT
        System.out.println("*****SELECTION SORT*****");
        int[] selection = copiar(datos);//crear una copia exacta para comparar
        ini = System.nanoTime();
        selectionSort(selection);
        fin = System.nanoTime();
        tiempo = fin - ini; //tiempo en enanosegundos para ordenar
        imprimir(selection); //imprimir el arreglo ordenado(para verificar)
        System.out.println("Tiempo SelectionSort: " + tiempo);
        System.out.println("*****INSERTION SORT*****");
        int[] insertion = copiar(datos);//crear una copia exacta para comparar
        ini = System.nanoTime();
        selectionSort(insertion);
        fin = System.nanoTime();
        tiempo = fin - ini; //tiempo en enanosegundos para ordenar
        imprimir(insertion); //imprimir el arreglo ordenado(para verificar)
        System.out.println("Tiempo SelectionSort: " + tiempo);
        System.out.println("*****BUBBLE SORT*****");
        int[] bubble = copiar(datos);//crear una copia exacta para comparar
        ini = System.nanoTime();
        bubbleSort(bubble);
        fin = System.nanoTime();
        tiempo = fin - ini; //tiempo en enanosegundos para ordenar
        imprimir(bubble); //imprimir el arreglo ordenado(para verificar)
        System.out.println("Tiempo SelectionSort: " + tiempo);
        System.out.println("*****QUICKSORT*****");
        int[] Sort = copiar(datos);//crear una copia exacta para comparar
        ini = System.nanoTime();
        bubbleSort(Sort);
        fin = System.nanoTime();
        tiempo = fin - ini; //tiempo en enanosegundos para ordenar
        imprimir(Sort); //imprimir el arreglo ordenado(para verificar)
        System.out.println("Tiempo SelectionSort: " + tiempo);
    }
    
    public static void llenar(int[] arreglo){
        //0 - 99
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = (int)(Math.random() * 100);
        }
    }
    
    public static void imprimir(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println("[" + arreglo[i] + "]");
        }
        System.out.println("");
    }
    
    public static int[] copiar(int[] arreglo){
        int[] copia = new int[arreglo.length];
         for (int i = 0; i < arreglo.length; i++) {
            copia[i] = arreglo[i];
        }
         return copia;
    }
    //DEPENDE DE VARIAS 
    //COMPARACION VS INTERCAMBIOS
    //CANTIDAD DE ELEMENTOS, A VECES, PARA POCOS ELEMENTOS, UN ALGORITMO O(N^2) ES MAS EFICAS
    //ESTADO DE DATOS
    //O(N^2)
    //COMPARACIONES O(N^2)
    //INTERCAMBIOS O(N)
    public static void selectionSort(int[] arreglo){
         for (int i = 0; i < arreglo.length; i++) {
             int min = i;
             for (int j = i + 1; j < arreglo.length; j++) {
                 if(arreglo[j] < arreglo[min])//buscamos el valor mas pequeño del arreglo
                     min = j;//nuevo minimo
             }//terminamos de comparar todo el arreglo 
             //intercambio  --> swap
             int temp = arreglo[min];
             arreglo[min] = arreglo[i];//movemos al minimo al incio del arreglo en desorden 
             arreglo[i] = temp;
        }
}
    public static void insertionSort(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
           int temp = arreglo[i];
           int insP = i;
            for (int j = i; j > 0; j--) {
                if(arreglo[j - 1] > temp){
                    arreglo[j] = arreglo[j - 1];
                    insP--;
                }else{
                    break;
                }
            }
            
        }
    }
    //O N^2
    public static void bubbleSort(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            for (int j = 0; j < arreglo.length; j++) {
                if(arreglo[j] > arreglo[j + 1]){
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }
    }
        public static void quickSort(int[] arreglo, int izquierda, int derecha){
    int i = izquierda;
    int j = derecha;
    int pivote = arreglo[(izquierda + derecha) / 2];
    while(i <= j){
        while(arreglo[i] < pivote){
            i++;
        }
        while(arreglo[j] > pivote){
            j--;
        }
        if(i <= j){
            int temp = arreglo[i];
            arreglo[i] = arreglo[j];
            arreglo[j] = temp;

            i++;
            j--;
        }
    }
    if(izquierda < j){
        quickSort(arreglo, izquierda, j);
    }
    if(i < derecha){
        quickSort(arreglo, i, derecha);
    }
}
        }
