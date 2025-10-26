package ejercicios;

import java.util.HashMap;

public class TwoSums {
    public static void main(String[] args) {

        int [] array1 = twoSum1(new int[]{2,3,5,6,2,-2,-9,13,13,13,13,13,13,13,13,13,13,13,17,1,2,1241,34,534} , 35);
        for (int i = 0;i<array1.length;i++){
            System.out.print(array1[i]+" ");
            System.out.println();
        }
        int [] array2 = twoSum2(new int[]{2,3,5,6,2,-2,-9,13,13,13,13,13,13,13,13,13,13,13,17,1,2,1241,34,534} , 35);
        for (int i = 0;i<array2.length;i++){
            System.out.print(array2[i]+" ");
            System.out.println();
        }
        int [] array3 = twoSum3(new int[]{2,3,5,6,2,-2,-9,13,13,13,13,13,13,13,13,13,13,13,17,1,2,1241,34,534} , 35);
        for (int i = 0;i<array3.length;i++){
            System.out.print(array3[i]+" ");
            System.out.println();
        }

    }
    public static int[] twoSum1(int[] nums, int target) {
        long startTime = System.nanoTime();

        HashMap<Integer,Integer> list = new HashMap<>();
        for(int i = 0; i<nums.length;i++){//recorre el array
            if(list.containsKey(target-nums[i])){ //busca inversamente de derecha a izquierda el valor de la resta 9 - (el valor actual)
                double seconds = (double) System.nanoTime() - startTime / 1_000_000_000.0;
                System.out.println("Tiempo de ejecución 1: " + seconds + " segundos");
                return new int[] {list.get(target-nums[i]),i};
            }
            list.put(nums[i],i); //si no encuentra el valor de la resta guarda el valor actual como key y value como indice
        }


        return  new int[] {};
    }

    public static int[] twoSum2(int[] nums, int target) {
        long startTime = System.nanoTime();

        for (int i = 0; i<nums.length; i++){
            for (int y = i+1; y<nums.length; y++){
                if(nums[i]+nums[y] == target){
                    double seconds = (double) System.nanoTime() - startTime / 1_000_000_000.0;
                    System.out.println("Tiempo de ejecución 2: " + seconds + " segundos");
                    return new int[] {i,y};
                }
            }
        }
        return  new int[] {};
    }
    public static int[] twoSum3(int[] nums, int target) {
        long startTime = System.nanoTime();
        for (int i=1; i < nums.length; i++) {
            for (int j=i; j < nums.length; j++) {
                if (nums[j]+nums[j - i] == target){
                    double seconds = (double) System.nanoTime() - startTime / 1_000_000_000.0;
                    System.out.println("Tiempo de ejecución 1: " + seconds + " segundos");
                    return new int[] {j, j - i};
                }
            }
        }
        return null;
    }
}