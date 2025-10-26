package ejercicios;

public class PrimeraOcurrencia {
    public static void main(String[] args) {
        String cadena = "mississippi";
        String in = "issip";
        //System.out.println(cadena.substring(1,5));
        System.out.println(strStr2(cadena,in));
    }


    public static int strStr1(String cadena, String in){
        if(cadena.length()<in.length()){
            return -1;
        }

        return cadena.indexOf(in);
    }

    public static int strStr2(String a, String in){
        if(a.length()<in.length()){
            return -1;
        }
        int ocurrencia = -1;
        char[] charsA = a.toCharArray();
        char[] charsIn = in.toCharArray();
        for (int i = 0; i < charsA.length; i++) {
            if(charsIn[0] == charsA[i]){
                int indexFinal = i+in.length();
                if(a.length()<indexFinal){
                    break;
                }
                String cadena = a.substring(i,indexFinal);
                if(cadena.equals(in)){
                    ocurrencia = i;
                    break;
                }
            }
        }
        return ocurrencia;
    }
}