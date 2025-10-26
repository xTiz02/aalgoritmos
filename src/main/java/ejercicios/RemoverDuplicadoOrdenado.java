package ejercicios;

import java.util.Arrays;

public class RemoverDuplicadoOrdenado {
    public static void main(String[] args) {
        int[] lista = new int[]{1,1,2,2,3,3,3,4,5};
        System.out.println(removeDuplicates(lista));
    }
    //1,2,3+,4+,3,3,3,4,5
    public static int removeDuplicates(int[] nums) {

        int index = 0;
        for (int i = 0; nums.length>i;i++){

            if(i == 0){
                index++;
                continue;
            }
            if(nums[i] != nums[i-1]){
                nums[index] = nums[i];
                index++;
            }
            Arrays.stream(nums).forEach(System.out::println);
            System.out.println("-----------------");


        }
        return index;
    }
}