package ejercicios;

public class NumerosUnicos {
    public static void main(String[] args) {
        int[] nums = {0,1,1,2,2,3,3,4,5};
        System.out.println(unicos(nums));
    }

    public static int unicos(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        int elementos = 0;
        int index = 0;

        for(int i = 1; i<nums.length;i++){
            if(nums[index]!=nums[i]){
                elementos++;
            }
            index++;
        }
        return elementos+1;
    }
}