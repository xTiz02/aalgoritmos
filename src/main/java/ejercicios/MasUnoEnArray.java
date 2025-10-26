package ejercicios;

import javax.swing.text.Utilities;

public class MasUnoEnArray {
    public static void main(String[] args) {
        int[] nums = {8,9,8};
        int[] n = plusOne(nums);
        for (int i = 0; i < n.length; i++) {
            System.out.println(n[i]);
        }

    }
    public static int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {

            if (digits[i] != 9) {
                digits[i] = digits[i] + 1;
                return digits;
            }
            digits[i] = 0;
        }
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
}