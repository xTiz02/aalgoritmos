package ejercicios;

public class NumeroPalindromo {

    public static void main(String[] args) {

        System.out.println(isPalindrome(121));
        System.out.println(isPalindrome2(122431221));
    }
    //entre 10 el residuo es de 1 cifra
    //entre 100 es de 2 cifras ...
    public static boolean isPalindrome(int x) {
        if(x==0){
            return true;
        }
        if(x<0 || x%10==0){
            return false;
        }
        int res = 0;
        while (x>res){ //en cada iteracion se va contruyendo el numero de iz a der
            res = res*10 + x%10;
            x = x/10;
        }
        System.out.println(x+"-"+res);
        return (x==res || x == res/10);
    }
    public static boolean isPalindrome2(int x) {
        if(x==0){
            return true;
        }
        if(x<0 || x%10==0){
            return false;
        }
        String number = String.valueOf(x);
        double digitsD = number.length();
        int  digits = number.length();
        double mid = Math.ceil(digitsD /2);
        char[] array = number.toCharArray();
        int i = 0;
        if(digits%2 ==0){
            while (mid>i){
                if(array[i]!=array[digits-(i+1)]){
                    return false;
                }
                i++;
            }
        }else {
            while (mid>i+1){
                if(array[i]!=array[digits-(i+1)]){
                    return false;
                }
                i++;
            }
        }
        return true;
    }
}
//int i = 7/2;
//double numeroOriginal = 3;
//
//// Redondeo hacia arriba
//double redondeoArriba = Math.ceil(numeroOriginal);
//        System.out.println("Redondeo hacia arriba: " + redondeoArriba);
//
//// Redondeo hacia abajo
//double redondeoAbajo = Math.floor(numeroOriginal);
//        System.out.println("Redondeo hacia abajo: " + redondeoAbajo);
//
//// Redondeo estándar
//long redondeoEstandar = Math.round(numeroOriginal);
//        System.out.println("Redondeo estándar: " + redondeoEstandar);