package ejercicios;

public class RomanAInteger {
    public static void main(String[] args) {
        System.out.println(romanToInt("MLXXXVII"));
    }
    static String x = "IV";
    public static int romanToInt(String s) {
        char[] digits = s.toCharArray();
        int number = 0;
        char next = 'N';
        char prev = 'N';
        for (int i = 0; i<digits.length;i++){
            if(i+1!=digits.length){
                next = digits[i+1];
            }
            if(i-1>=0){
                prev = digits[i-1];
            }
            if(digits[i] == 'I'){
                if(next == 'V'){
                    number +=4;
                    continue;
                }
                if(next == 'X'){
                    number +=9;
                    continue;
                }
                number +=1;
            }
            if(digits[i] == 'V'){
                if(prev == 'I'){
                    continue;
                }
                number +=5;
            }
            if(digits[i] == 'X'){
                if(prev == 'I'){
                    continue;
                }
                if(next == 'L'){
                    number +=40;
                    continue;
                }
                if(next == 'C'){
                    number +=90;
                    continue;
                }
                number += 10;
            }
            if(digits[i] == 'L'){
                if(prev == 'X'){
                    continue;
                }
                number += 50;
            }
            if(digits[i] == 'C'){
                if (prev == 'X'){
                    continue;
                }
                if(next == 'D'){
                    number +=400;
                    continue;
                }
                if(next == 'M'){
                    number +=900;
                    continue;
                }
                number += 100;
            }
            if(digits[i] == 'D'){
                if (prev == 'C'){
                    continue;
                }
                number += 500;
            }
            if(digits[i] == 'M'){
                if (prev == 'C'){
                    continue;
                }
                number += 1000;
            }
        }
        return number;
    }
}
//Ise puede colocar antes de V(5) y X(10) para formar 4 y 9.
//Xse puede colocar antes de L(50) y C(100) para formar 40 y 90.
//Cse puede colocar antes de D(500) y M(1000) para formar 400 y 900.