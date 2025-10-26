public class Ejemplo {
    public static void main(String[] args) {
        /*
        * Escribe una función en Java que tome un arreglo de enteros y devuelva
el producto de todos los números impares positivos en el arreglo.
Por ejemplo, si el arreglo es {2, 7, 9}, los impares positivos son 7 y 9, y
su producto es 63.*/

        int[] lista = new int[]{2,7,9,-3};
        System.out.println(fun(lista));
    }



    public static int fun(int[] lista){
        int producto = 1;
        for(int i = 0; i<lista.length; i++){

            if(lista[i]>0 && lista[i]%2 !=0){
                producto = producto*lista[i];
            }
        }

        return producto;
    }
}