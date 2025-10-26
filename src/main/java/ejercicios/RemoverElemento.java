package ejercicios;

import java.util.Arrays;
import java.util.stream.Stream;

public class RemoverElemento {
    public static void main(String[] args) {

        int[] lista = new int[]{2,2,3,3};
        System.out.println(removeElement(lista, 3));
    }

    public static int removeElement(int[] nums, int val) {
        int[] listaNueva = new int[nums.length];
        int index = 0;
        int coincidencias = 0;
        for (int i = 0; nums.length>i; i++){
            if(nums[i] != val) {
                listaNueva[index] = nums[i];
                index++;
                continue;
            }
            coincidencias++;
        }


        while (listaNueva.length > index){
            listaNueva[index] = 0;
            index++;
        }

        Arrays.stream(listaNueva).forEach(System.out::println);


        return listaNueva.length-coincidencias;
    }
}