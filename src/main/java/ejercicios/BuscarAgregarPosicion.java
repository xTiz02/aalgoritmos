package ejercicios;

public class BuscarAgregarPosicion {
    public static void main(String[] args) {
        int[] nums = {1,3,5,6};
        int target = 3;
        System.out.println(searchInsert2(nums, target));
    }

    public static int searchInsert(int[] nums, int target) {

            int index = 0;
            for (int i = 0; i < nums.length; i++) {
                if(nums[i] == target){
                    index = i;
                    break;
                }
                if(nums[i] < target){
                    index = i + 1;
                }else {
                    break;
                }
            }
            return index;
    }

    public static int searchInsert2(int[] nums, int target) {

        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] <= target){
                index = nums[i] == target ? i : i+1;
                continue;
            }
            break;
        }
        return index;
    }
}